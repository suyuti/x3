#!/bin/sh
# *************************************************************************
# This script is used to set up WebLogic environment of MKS and it must 
# be sourced before starting managed servers(e.g. in setDomainEnv.sh).
# *************************************************************************



########################################################################
# Language and Region Configuration
#
# TODO: Uygulama UTF-8'e gectikten sonra asagidakilere gerek kalmayabilir.
#       En azindan artik JVM -Duser.region parametresini kullanmiyor.
######################################################################## 
# Set all the locale configuration as Turkish locale
#export LC_ALL=tr_TR.iso88599

# Since WebLogic does not start with Turkish setting, override some
# of the Turkish locale settings with English locale, so that it will 
# start up successfully.
#JAVA_OPTIONS="${JAVA_OPTIONS} -Duser.language=en -Duser.region=US"


########################################################################
# MKS Configuration
######################################################################## 
# Her instance'in kendine ait konfigurasyon dosyasi bulunuyor.
MKS_CLASSPATH=${MKS_HOME}/conf/instances/${INSTANCE}/CLASSPATH
CLASSPATH="${CLASSPATH}:${MKS_CLASSPATH}"


########################################################################
# AURORA Configuration
######################################################################## 
AURORA_CLASSPATH=${MKS_HOME}/conf/mkk/ADS/AS/CLASSPATH
CLASSPATH="${CLASSPATH}:${AURORA_CLASSPATH}"


########################################################################
# AURORA - JasperReports Configuration
######################################################################## 
# Adds all the jar files found in ${MKS_HOME}/shared/mkk/ADS/AS/lib 
# to JASPER_CLASSPATH
JASPER_CLASSPATH=
for i in $(ls ${MKS_HOME}/conf/mkk/ADS/AS/lib/*.jar)
do
  JASPER_CLASSPATH=${JASPER_CLASSPATH}:${i}
done
JAVA_OPTIONS="${JAVA_OPTIONS} -Djasper.reports.compile.class.path=${JASPER_CLASSPATH}" 

########################################################################
# AURORA - JasperReports Configuration
# https://support.oracle.com/epmos/faces/DocumentDisplay?_afrLoop=20029849811067&parent=EXTERNAL_SEARCH&sourceId=PROBLEM&id=2616175.1&_afrWindowMode=0&_adf.ctrl-state=1c97lwb9sq_4
# MKS3-2073
######################################################################## 
JAVA_OPTIONS="${JAVA_OPTIONS} -Doracle.jdbc.fanEnabled=false"

########################################################################
#
# Globalization Support for the Oracle Thin Driver
# https://goo.gl/jVBwZg
# MKS2-3949
#
#########################################################################

ORACLE_NLS_CLASSPATH=${MKS_HOME}/weblogic/oracle_common/modules/oracle.nlsrtl/orai18n.jar:${MKS_HOME}/weblogic/oracle_common/modules/oracle.nlsrtl/orai18n-mapping.jar
CLASSPATH="${CLASSPATH}:${ORACLE_NLS_CLASSPATH}"



########################################################################
# Takasbank's IBM MQ Configuration
#
#  IBM MQ 7.5 libs:
#  Following libraries are required. But, it is enough to add only two of them
#  to the classpath as they already load the others.
#  com.ibm.mq.jar
#  com.ibm.mq.headers.jar
#  com.ibm.mq.jmqi.jar
#  com.ibm.mqjms.jar
#  connector.jar
#  dhbcore.jar
#  fscontext.jar
#  jms.jar
#  jndi.jar
#  jta.jar
#  providerutil.jar
#  -----------------------------
#  IBM MQ 9.2 libs: 
#  Following libraries are required. But, it is enough to add only com.ibm.mq.allclient.jar
#  to the classpath as it load the others. 
#  com.ibm.mq.allclient.jar
#  providerutil.jar
#  jms.jar
#  org.json.jar
#  fscontext.jar
######################################################################## 
IBMMQ_CLASSPATH=${MKS_HOME}/lib/ibmmq/com.ibm.mq.jar:${MKS_HOME}/lib/ibmmq/com.ibm.mqjms.jar:${MKS_HOME}/lib/ibmmq/com.ibm.mq.allclient.jar
CLASSPATH="${CLASSPATH}:${IBMMQ_CLASSPATH}"


if [[ ${INSTANCE} == oi* ]]; then
  export CLUSTERNAME=oi
  elif [[ ${INSTANCE} == senk* ]]; then
    export CLUSTERNAME=senk
  elif [[ ${INSTANCE} == asenk* ]]; then
    export CLUSTERNAME=asenk
  elif [[ ${INSTANCE} == rapor* ]]; then
    export CLUSTERNAME=rapor
  elif [[ ${INSTANCE} == jms*  ]]; then
    export CLUSTERNAME=jms
  elif [[ ${INSTANCE} == tvs*  ]]; then
    export CLUSTERNAME=tvs
  elif [[ ${INSTANCE} == ehaciz*  ]]; then
    export CLUSTERNAME=ehaciz
  elif [[ ${INSTANCE} == dpsenk*  ]]; then
    export CLUSTERNAME=dpsenk
  elif [[ ${INSTANCE} == turib*  ]]; then
    export CLUSTERNAME=turib
  else
    export CLUSTERNAME=none
fi


########################################################################
# Wily Configuration
#
# To enable JMX monitoring, we need to create a Startup Class on WebLogic 
# Administration Console and set its Name and ClassName to 
# com.wily.introscope.api.weblogic.IntroscopeStartupClass.
#  
# If Wily agent is not enabled but the startup class exists, following 
# non-important exception will be thrown:
#
# <BEA-000286> <Failed to invoke startup class "Introscope Startup Class", \
#  java.lang.ClassNotFoundException: com.wily.introscope.api.weblogic.IntroscopeStartupClass.
######################################################################## 
WILY_HOME="${MKS_HOME}/wily"
WILY_CLASSPATH=${WILY_HOME}/common/WebAppSupport.jar
WILY_ARGS="-javaagent:${WILY_HOME}/Agent.jar -Dcom.wily.introscope.agentProfile=${WILY_HOME}/core/config/IntroscopeAgent.profile -Dcom.wily.introscope.agent.agentName=${CONF_MKS_DOMAIN}//${INSTANCE}"

# Appdynamics Conf
# APPDYNAMICS_ARGS="-javaagent:/mw/appdynamics/javaagent/javaagent.jar -Dappdynamics.agent.applicationName=${CONF_MKS_DOMAIN} -Dappdynamics.agent.tierName=${INSTANCE} -Dappdynamics.agent.nodeName=$(hostname)//${INSTANCE}"
# Appdynamics Last Conf
APPDYNAMICS_ARGS="-javaagent:/mw/appdynamics/javaagent/javaagent.jar -Dappdynamics.agent.applicationName=${CONF_MKS_DOMAIN} -Dappdynamics.agent.tierName=${CLUSTERNAME} -Dappdynamics.agent.nodeName=${INSTANCE}.$(hostname) -Dappdynamics.agent.maxMetrics=8000 -Dappdynamics.agent.uniqueHostId=$(hostname).mkk.com.tr"

# Wily APM DX Configuration which is installed for PoC 20200171
WILY2_HOME="${MKS_HOME}/wily"
WILY2_CLASSPATH=${WILY2_HOME}/common/WebAppSupport.jar
WILY2_ARGS="-javaagent:${WILY2_HOME}/Agent.jar -Dcom.wily.introscope.agentProfile=${WILY2_HOME}/core/config/IntroscopeAgent.profile -Dcom.wily.introscope.agent.agentName=${CONF_MKS_DOMAIN}//${INSTANCE}"

# Glowroot APM Agent Conf
GLOWROOT_ARGS="-javaagent:/mw/tools/glowroot/latest/glowroot.jar -Dglowroot.collector.address=http://mercektest.mkk.com.tr:8182 -Dglowroot.multi.dir=true -Dglowroot.agent.id=${CONF_MKS_DOMAIN}::${CLUSTERNAME}::${INSTANCE}::"

# This option is about which APM tool will be used: wily/appdynamics
whichAPM=${CONF_MANAGED_INSTANCES_WHICH_APM}

if [[ ${whichAPM} = wily ]]; then
  CLASSPATH="${CLASSPATH}:${WILY_CLASSPATH}"
  JAVA_OPTIONS="${JAVA_OPTIONS} ${WILY_ARGS}"
elif [[ ${whichAPM} = appdynamics ]]; then
  JAVA_OPTIONS="${JAVA_OPTIONS} ${APPDYNAMICS_ARGS}"
elif [[ ${whichAPM} = glowroot ]]; then
  JAVA_OPTIONS="${JAVA_OPTIONS} ${GLOWROOT_ARGS}"
elif [[ ${whichAPM} = wily2 ]]; then
  CLASSPATH="${CLASSPATH}:${WILY2_CLASSPATH}"
  JAVA_OPTIONS="${JAVA_OPTIONS} ${WILY2_ARGS}"
fi


########################################################################
# Memory Configuration
######################################################################## 
MEM_ARGS="${CONF_MANAGED_INSTANCES_MEM_ARGS}"


########################################################################
# WebLogic Debug Configuration
#
# TODO: Bu parametreler WebLogic 12c icin gecerli olmayabilir
######################################################################## 
WLS_DEBUG_ENABLED=false
WLS_DEBUG_ARGS=
if [[ "${WLS_DEBUG_ENABLED}" = "true" ]] ; then

  # JMS debug parameters
  # ----------------------
  # -Dweblogic.debug.DebugJMSDistTopic=true -Dweblogic.debug.DebugJMSMessagePath=true
  # -Dweblogic.Debug.DebugJMSBackEnd=true -Dweblogic.Debug.DebugJMSXA=true 
  # -Dweblogic.Debug.DebugJMSFrontEnd=true -Dweblogic.Debug.DebugJMSCommon=true 
  # -Dweblogic.Debug.DebugJMSConfig=true -Dweblogic.Debug.DebugJMSStore=true -Dweblogic.Debug.DebugJMSBoot=true
  WLS_JMS_DEBUG_ARGS="-Dweblogic.debug.DebugJMSCommon=true -Dweblogic.ejb.jms.connect.debug=true -Dweblogic.ejb.jms.connect.verbose=true -Dweblogic.ejb20.jms.poll.debug=true -Dweblogic.ejb20.jms.poll.verbose=true"   
  WLS_DEBUG_ARGS="${WLS_DEBUG_ARGS} ${WLS_JMS_DEBUG_ARGS}"

  # JTA debug parameters
  # -----------------------
  WLS_JTA_DEBUG_ARGS=
  WLS_DEBUG_ARGS="${WLS_DEBUG_ARGS} ${WLS_JTA_DEBUG_ARGS}"

  JAVA_OPTIONS="${JAVA_OPTIONS} -Dweblogic.Debug=${WLS_DEBUG_ARGS}"
  
fi 

########################################################################
# WLUPG-1140
######################################################################## 
JAVA_OPTIONS="${JAVA_OPTIONS} -Dweblogic.DefaultProtocol=t3s"

########################################################################
# Logging Configuration
######################################################################## 
JAVA_OPTIONS="${JAVA_OPTIONS} \
  -Djava.util.logging.config.file=${MKS_HOME}/conf/logging.properties \
  -Dlog4j2.contextSelector=org.apache.logging.log4j.core.async.AsyncLoggerContextSelector \
  -XX:+HeapDumpOnOutOfMemoryError \
  -XX:HeapDumpPath=${DOMAIN_HOME}/servers/${INSTANCE}/logs/${INSTANCE}.java_pid.hprof \
  -XX:ErrorFile=${DOMAIN_HOME}/servers/${INSTANCE}/logs/hs_err_pid.log \
  -XX:+PrintGCCause -XX:+PrintGCDateStamps -XX:+PrintGCDetails \
  -verbose:gc -Xloggc:${DOMAIN_HOME}/servers/${INSTANCE}/logs/${INSTANCE}.gc.log \
  -Djava.io.tmpdir=/mw/mks/temp \
  -Dweblogic.oif.serialFilterScope=weblogic"
  
export CLASSPATH JAVA_OPTIONS MEM_ARGS

#echo "-->wlsMngConf.sh:JAVA_OPTIONS: $JAVA_OPTIONS"
#echo "-->wlsMngConf.sh:CLASSPATH: $CLASSPATH"
#echo "-->wlsMngConf.sh:MEM_ARGS: $MEM_ARGS"