package tr.com.mkk.ksp.emkt.engine;

import org.testng.annotations.Test;

import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.SignUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class MutabakatRaporAlTest {

	@Test
	public void test() throws Exception {
		// beta ortamı privateKey : select key_value from
		// NOTIF_PRIVATE_KEYS a where record_status='A' and
		// private_key_code='2';
		String privateKey = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDh2c22wwmmNeafNB+K91vBWx8B03J2xMZCKhshEgzpuuCNMFRD6o6p0GyK7vroCPdg4zTqRVjVUJKTlZMRJjcg94dGuyElh3BPAnet6vssIpvyEitdZLGXs6l9rPRPBZS1zNDI6Y0zInMqHlMgxYvgA/KyuKMMcIA5XLZmG2x4VI5Oq4fBhFQmniOM52uWCS2TLNC/+DuRuTIV7kH1xIVvaLpqfAt+gIzBuPHtdg6o+OBayijTbvVBHtPzKne+o3cvwoZSRXLmM4QW4F9GeS+fOS29Fjp8vRb7Jiuf3BtLFKEgxfBh16+62l/NZq7ue720J6IQz3JWw2A5XNmE+8QjAgMBAAECggEBAJFdpOCLbHyEmOnDnMHPMEmlorGELVpwkMMpYsjIW3NdCwcVIkeMg0Kdmh9abjhG/SJpWzemZuT1tUI0tbIGDNm1OGa4Lz9+izTve6R/aCciJ4mJVEwKcZwY0XDIj38FMpBJQeDvIijVdZaYahzfyYXoRJ/v41IwXveMywGxiQFxBRVQQ2zHBn4S8wUg4RYpK60uFvKi+i/BHvHSYGSrwb8l7Hrbb7YDbtBqRPaft5gzZHGWDYxJ3F7kYJf024el+CvzXfp4ESGqj13JIV4cfGUNkTvZrZmGa7tfwNGOmAV6jD1M8KLg5vmtcu1cUEkmsSB1nYzxe6Faw9eI8MizJnECgYEA/pkgNK3AKPaI8DNr0Yge5wKa7txLU74rbqvTP80mkB5ddE0fy/7CzXa4GJP4Wy73FfuZFLqDsCnMLMmy63IqzgeIYpC6two4wrw+FLHC/7Cu+DMQXYnfpIbotIpQEh630KzB8FkY5U7wTaS6pQFDf+5WSdNkdR6dvAQ2f6gIJg8CgYEA4xgoBSIyC5L5N1SOMhlofH2+1ALoGNWuncgFODn/X9VGrc3I8HXg2E9g5lsgIPwq6OSF9sUou2sw6azviLoj3dw8Ee0tZV3LxoKytPY9i7iiwyfC4KGdK10e3UoPHYcv1T+iLm0dvwheeDJ1sxuOYdPO56he4lpl0bwnmWtRNK0CgYEAtqHZfHB3O+s96DC60x+2KzivM1FLp9LvDQCtFUNwuklN+LOqb4dc7k6PWPIsYhyammZVNY1mEeSp1icJ9eN72TeGGk5/4fWvKeInFmk93HU9zkWzI6ZXi4pLO9dMAPOQIF0M8gC33yZ1Mv1L9jml1gt+Uo8VrP49YDYVchVzYvkCgYBe4PfPdUL9bPFseYpTSiRKZur0fyZjQduLlkb//9M/Qcce1GxQcp93IGr2sznQLirrVJbXy/XBn/42kwcc09AqYFpEjxg5Up/Rl0d8rah3GLP/3zvfSAZ3WJeNkuSPzKxiZwymYvZbmu6FP2fHZgrtumWmicTiwyvpHbhZs+mgnQKBgHdVhoV7N0P31tdMgAiyq2sn1C4if7b0PUhcedI/r14PZW06y+A4sC4m3gOyoMfvanzo0JxHXFq3rPkaVEBhuiR1NWyON9lS4Hg7ZA1ekJJEkAiwzko3qHQN/AjotJ9V50d69z8iCyFrefqLxQjYhtr4NR7UOCHBNG4PsZT6p/kS";
		// beta ortamı certificate : select cert from mbr_users a,certificates b
		// where a.cert_id_oid=b.objid and a.mbr_usercode = 'EMKTUSER';
		String certificate = "MIIDaTCCAlGgAwIBAgIICnvmMd58588wDQYJKoZIhvcNAQELBQAwPjEgMB4GA1UEAwwXVGVzdCBQYXltZW50IFN5c3RlbXMgQ0ExDTALBgNVBAoMBFRDTUIxCzAJBgNVBAYTAlRSMB4XDTEzMDQwMTA3MDYxM1oXDTIzMDcwODA3MDYxM1owKjENMAsGA1UEAwwEMDc3NzEMMAoGA1UECgwDS0FTMQswCQYDVQQGEwJUUjCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBALR5Bx0SwqvOPL1ovuLEhN6WDl83MzKOMAWoigD+pPKsqzfj8HXJbdXYJUvCw8secawqPWGd2nmxhiyYcgdDb/q9JZUGp7ZySNk+I8xbswjqyOlwyroPHEg8ba/WNO3Z+A9SYrHOVFOtvCwrID8PLITgrhefddhBdp1XrYzdTIfBsulphWohDb8/nxDalvdMzmIuI5oTNL2HXXTuLU3qwznSwe2t/cm+q7f9tClh7Au0fvR1V58gi8lOhdq/UGOQfFLhm27XVbAIKbDB8ccssS7gnz0SIiORyVUa2nCDDxuh5+YEeoVYgWifG9vcxnPy13GLo70Un/YEsNHS0z/fgOcCAwEAAaN/MH0wHQYDVR0OBBYEFE1A1cw8O4jDxzbg1xandZW24o6lMAwGA1UdEwEB/wQCMAAwHwYDVR0jBBgwFoAU666pDUL1m6uvLBywBOqetr0uHq0wDgYDVR0PAQH/BAQDAgTwMB0GA1UdJQQWMBQGCCsGAQUFBwMBBggrBgEFBQcDAjANBgkqhkiG9w0BAQsFAAOCAQEADWwEW0JZMj2cURc9AQvx02t7xK9+SpZfYlR/wQh4NThhpSjni4xQcNcSC+gCw+gm41dsTHpdUhI1hp8pSsoCRZMjauYua6B+CdBWpEBzGAq1U64vDEtoubO55uLRSC+VooZy9bD16pHYsDmhg9pvTaJUCfk2zWWVqPmxMZSFtG6BZcik8IS7Nwcs2f294D1tl0KtqX3TkKvODkqmaxDwYYH9WFZG+7muRTK4G4X78/O4GpfUKg5Av3nA3Jh0tK5aN2vev1hb6mWrJcVSNZH1jSsunPHbiRvKjHucwNa6LlHrftgFXZwcoH/200k5AppGC9kMKG8wrI/w5VGzxvBNQQ==";
		// TCMB'den gelen şifreli data
		String fileData = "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";

		String xmlFile = "";

		try {
			byte[] decryptedData = SignUtil.getInstance().decryptCipherText(Base64Util.getBase64Decoder(fileData), privateKey);

			String binaryData = new String(decryptedData, KSPConstants.ENCODING_ISO_8859_1);
			String signatureValue = binaryData.substring(0, binaryData.indexOf("[KASIMZA]"));
			binaryData = binaryData.substring(binaryData.indexOf("[KASIMZA]") + 9);

			if (SignUtil.getInstance().verifyForEmkt(binaryData.getBytes(KSPConstants.ENCODING_ISO_8859_1),
					signatureValue.getBytes(KSPConstants.ENCODING_ISO_8859_1), certificate)) {
				// byte to string veri kaybı olmaması için ISO-8859-1
				// kullanılmak zorunda. Ama �ok daha iyi y�ntem byte string
				// d�n���m� base64 �zerinden yap�lmal�.
				xmlFile = FileUtil.decompress(binaryData, KSPConstants.ENCODING_ISO_8859_1);

				// String fileName = "RAPOR_" + new MKKDate() + ".xml";
				// FileUtil.writeBytesAndFtpFile(fileName,
				// xmlFile.getBytes(KSPConstants.ENCODING_UTF8),
				// KSPConstants.EMKT, KSPConstants.FTP_HOST_ADUP_GELEN_ID);

			}
			else {
				throw new Exception("Emkt mutabakat raporu verify edilemedi!..");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}
