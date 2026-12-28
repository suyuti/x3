#!/bin/sh
# *************************************************************************
# This script is used to set up WebLogic environment of MKS and it must 
# be sourced by start and stop scripts of admin and managed servers. 
# *************************************************************************

########################################################################
# Configuration File Loading
########################################################################
. ${MKS_HOME}/conf/conf.sh
  

########################################################################
# Pre-check and domain configuration
########################################################################
# CONF_MKS_DOMAIN must be set before calling this script.
if [[ "${CONF_MKS_DOMAIN}" = "" ]] ; then
  echo "CONF_MKS_DOMAIN variable is not set. (e.g. mksdev). Please check "
  echo "conf.sh file."
  exit 1
fi
JAVA_OPTIONS="${JAVA_OPTIONS} -Ddomain=${CONF_MKS_DOMAIN} -Duser.timezone=GMT+3"

# DOMAIN_HOME variable is set in setDomainEnv.sh before this script
# is invoked. Therefore, we extract domain name(DOMAIN) from
# DOMAIN_HOME. Domain name is the name of the most inner(the last) 
# directory of path defined by DOMAIN_HOME. For example, if 
# DOMAIN_HOME is "/mw/mks/domains/jmsdm"
# then DOMAIN is jmsdm.
DOMAIN=$(basename $DOMAIN_HOME)
JAVA_OPTIONS="${JAVA_OPTIONS} -Dweblogic.Domain=${DOMAIN}"

# Sadece hata anında SQL'i ve hata mesajını (ORA-...) basan yardımcıyı AÇ
JAVA_OPTIONS="${JAVA_OPTIONS} -Dorg.hibernate.engine.jdbc.spi.SqlExceptionHelper=DEBUG"

# SERVER_NAME variable is set in setDomainEnv.sh before this script
# is invoked. We instead use INSTANCE variable throught the scripts.
# Therefore we need to set INSTANCE variable to SERVER_NAME.
INSTANCE="${SERVER_NAME}"
#echo "-->wlsCommconf.sh:DOMAIN: $DOMAIN"
#echo "-->wlsCommconf.sh:SERVER_NAME: $SERVER_NAME"
#echo "-->wlsCommconf.sh:INSTANCE: $INSTANCE"

########################################################################
# WebLogic Patch Configuration
#
# TODO: WebLogic 12c icin gecerli degil!
########################################################################
# Adds all the jar files found in ${MKS_HOME}/lib/wlspatch to 
# WLS_PATCH_CLASSPATH
#WLS_PATCH_CLASSPATH=
#for i in `ls ${MKS_HOME}/lib/wlspatch/*.jar`
#do
#  WLS_PATCH_CLASSPATH=${WLS_PATCH_CLASSPATH}:${i}
#done
#CLASSPATH="${WLS_PATCH_CLASSPATH}:${CLASSPATH}"


########################################################################
# SSL Configuration
########################################################################
SSL_ENABLED=true
SSL_DEBUG_ENABLED=false
SSL_PARAMS=
if [[ "${SSL_ENABLED}" = "true" ]] ; then

  SSL_PARAMS="-Dweblogic.security.SSL.ignoreHostnameVerification=true \
    -Dweblogic.security.SSL.trustedCAKeyStore=${MKS_HOME}/cert/mkk_wildcard_intranet_trust.jks \
    -Djavax.net.ssl.trustStore=${MKS_HOME}/cert/mkk_wildcard_intranet_trust.jks \
    -Djavax.net.ssl.trustStorePassword=pass123"

  if [[ "${SSL_DEBUG_ENABLED}" = "true" ]] ; then
    SSL_PARAMS="${SSL_PARAMS} \
         -Djavax.net.debug=all  \
         -Dssl.debug=true -Dweblogic.StdoutDebugEnabled=true"
  fi
  
  JAVA_OPTIONS="${JAVA_OPTIONS} ${SSL_PARAMS}"
    
fi


########################################################################
# JVM Optimization
########################################################################
# When this parameter is not passed, mostly, WebLogic start and stop 
# operations take too long in "Red Hat Enterprise Linux Server release 
# 5.8 (Tikanga)" with "Java HotSpot(TM) Client VM (build 1.4.2_19-b04,
# mixed mode)". For example, we have come accross this problem in
# bingol1 machine.
# 
# This behaviour does not occur in Beta release of "Red Hat Enterprise 
# Linux Server release 5.8 (Tikanga)" with the same JVM. For example 
# we have not seen such problem in lule machine.
#
# Please see EGK-685 for more information.
JAVA_OPTIONS="${JAVA_OPTIONS} -Djava.security.egd=file:/dev/./urandom"
                              

########################################################################
# Other Configuration
######################################################################## 
JAVA_OPTIONS="${JAVA_OPTIONS} -Djava.awt.headless=true -showversion"

# My Oracle Support - Doc ID 1533232.1
#
# Although *.log files of admin and managed instances says 
# javax.management.builder.initial = weblogic.management.jmx.mbeanserver.WLSMBeanServerBuilder 
# is defined, we still get a warning. Following parameter fixes this.
JAVA_OPTIONS="${JAVA_OPTIONS} -Djavax.management.builder.initial=weblogic.management.jmx.mbeanserver.WLSMBeanServerBuilder"

export JAVA_OPTIONS