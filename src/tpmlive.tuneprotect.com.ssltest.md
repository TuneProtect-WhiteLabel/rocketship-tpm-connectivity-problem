[1m
#####################################################################[m
  [1mtestssl.sh[m version [1m3.2.3[m from [1mhttps://testssl.sh/[m
[1m
  This program is free software. Distribution and modification under
  GPLv2 permitted. USAGE w/o ANY WARRANTY. USE IT AT YOUR OWN RISK![m

  Please file bugs @ [1mhttps://testssl.sh/bugs/[m
[1m#####################################################################[m

  Using [3mOpenSSL 1.0.2-bad (Mar 28 2025)[m  [~183 ciphers]
  on 022bafd3f04c:/home/testssl/bin/openssl.Linux.x86_64

[7m Start 2026-07-03 09:00:21        -->> 203.223.132.187:443 (tpmlive.tuneprotect.com) <<--[m

 rDNS (203.223.132.187): --
 Service detected:       HTTP

[1m[4m Testing protocols [m[4mvia sockets except NPN+ALPN [m

[1m SSLv2      [m[1;32mnot offered (OK)[m
[1m SSLv3      [m[1;32mnot offered (OK)[m
[1m TLS 1      [m[1;33moffered[m (deprecated)
[1m TLS 1.1    [m[1;33moffered[m (deprecated)
[1m TLS 1.2    [m[1;32moffered (OK)[m
[1m TLS 1.3    [mnot offered and downgraded to a weaker protocol
[1m NPN/SPDY   [mnot offered
[1m ALPN/HTTP2 [mhttp/1.1 (offered)

[1m[4m Testing cipher categories [m

[1m NULL ciphers (no encryption)                      [m[1;32mnot offered (OK)[m
[1m Anonymous NULL Ciphers (no authentication)        [m[1;32mnot offered (OK)[m
[1m Export ciphers (w/o ADH+NULL)                     [m[1;32mnot offered (OK)[m
[1m LOW: 64 Bit + DES, RC[2,4], MD5 (w/o export)      [m[0;32mnot offered (OK)[m
[1m Triple DES Ciphers / IDEA                         [mnot offered
[1m Obsoleted CBC ciphers (AES, ARIA etc.)            [m[1;33moffered[m
[1m Strong encryption (AEAD ciphers) with no FS       [m[0;32moffered (OK)[m
[1m Forward Secrecy strong encryption (AEAD ciphers)  [m[0;33mnot offered[m


[1m[4m Testing server's cipher preferences [m

Hexcode  Cipher Suite Name (OpenSSL)       KeyExch.   Encryption  Bits     Cipher Suite Name (IANA/RFC)
-----------------------------------------------------------------------------------------------------------------------------
[4mSSLv2[m
 - 
[4mSSLv3[m
 - 
[4mTLSv1[m (server order)
 x35     AES256-SHA                        RSA        AES         256      TLS_RSA_WITH_AES_256_CBC_SHA                       
 x2f     AES128-SHA                        RSA        AES         128      TLS_RSA_WITH_AES_128_CBC_SHA                       
[4mTLSv1.1[m (server order)
 x35     AES256-SHA                        RSA        AES         256      TLS_RSA_WITH_AES_256_CBC_SHA                       
 x2f     AES128-SHA                        RSA        AES         128      TLS_RSA_WITH_AES_128_CBC_SHA                       
[4mTLSv1.2[m (server order)
 x9d     AES256-GCM-SHA384                 RSA        AESGCM      256      TLS_RSA_WITH_AES_256_GCM_SHA384                    
 x9c     AES128-GCM-SHA256                 RSA        AESGCM      128      TLS_RSA_WITH_AES_128_GCM_SHA256                    
 x3d     AES256-SHA256                     RSA        AES         256      TLS_RSA_WITH_AES_256_CBC_SHA256                    
 x3c     AES128-SHA256                     RSA        AES         128      TLS_RSA_WITH_AES_128_CBC_SHA256                    
 x35     AES256-SHA                        RSA        AES         256      TLS_RSA_WITH_AES_256_CBC_SHA                       
 x2f     AES128-SHA                        RSA        AES         128      TLS_RSA_WITH_AES_128_CBC_SHA                       
[4mTLSv1.3[m
 - 

[1m Has server cipher order?     [m[1;32myes (OK)[m


[1m[4m Testing robust forward secrecy (FS)[m[4m -- omitting Null Authentication/Encryption, 3DES, RC4 [m

[0;33m No ciphers supporting Forward Secrecy (FS) offered[m

[1m[4m Testing server defaults (Server Hello) [m

[1m TLS extensions (standard)    [m"status request/#5"
                              "application layer protocol negotiation/#16"
                              "extended master secret/#23"
                              "renegotiation info/#65281"
[1m Session Ticket RFC 5077 hint [mno -- no lifetime advertised
[1m SSL Session ID support       [myes
[1m Session Resumption           [mTickets no, ID: no
[1m TLS clock skew[m               -13 sec from localtime
[1m Client Authentication        [mnone
[1m Signature Algorithm          [m[0;32mSHA256 with RSA[m
[1m Server key size              [mRSA 2048 bits (exponent is 65537)
[1m Server key usage             [mDigital Signature, Key Encipherment
[1m Server extended key usage    [mTLS Web Server Authentication, TLS Web Client Authentication
[1m Serial                       [mAF245B476C06A99F (OK: length 8)
[1m Fingerprints                 [mSHA1 AC3B28C4FDDE2E1CE58DEC77087EB0DD848A67CD
                              SHA256 E1684DDE73DFE41732937D018D588E4CC97C2A74D8A9ED7947BC3E7EDD954A24
[1m Common Name (CN)             [m[3m*.tuneprotect.com [m (request w/o SNI didn't succeed)
[1m subjectAltName (SAN)         [m[3m*.tuneprotect.com tuneprotect.com [m
[1m Trust (hostname)             [m[0;32mOk via SAN wildcard and CN wildcard[m (SNI mandatory)
                              [1;33mwildcard certificate[m could be problematic, see other hosts at
                              https://search.censys.io/search?resource=hosts&virtual_hosts=INCLUDE&q=E1684DDE73DFE41732937D018D588E4CC97C2A74D8A9ED7947BC3E7EDD954A24
[1m Chain of trust[m               [0;32mOk   [m[0;35m[m
[1m EV cert[m (experimental)       no 
[1m Certificate Validity (UTC)   [m[0;31mexpires < 30 days (15)[m (2025-06-17 05:31 --> 2026-07-19 05:31)
[1m ETS/"eTLS"[m, visibility info  not present
[1m Certificate Revocation List  [mhttp://crl.godaddy.com/gdig2s1-50491.crl
[1m OCSP URI                     [mhttp://ocsp.godaddy.com/
[1m OCSP stapling                [m[0;32moffered[m, [0;32mnot revoked[m
[1m OCSP must staple extension   [m--
[1m DNS CAA RR[m (experimental)    [1;33mnot offered[m
[1m Certificate Transparency     [m[0;32myes[m (certificate extension)
[1m Certificates provided[m        3
[1m Issuer                       [m[3mGo Daddy Secure Certificate Authority - G2[m ([3mGoDaddy.com, Inc.[m from [3mUS[m)
[1m Intermediate cert validity   [m#1: [0;32mok > 40 days[m (2031-05-03 07:00). [3mFIXME: cn error[m <-- [3mGo Daddy Root Certificate Authority - G2[m
                              #2: [0;32mok > 40 days[m (2031-05-30 07:00). [3mGo Daddy Root Certificate Authority - G2[m <-- [3mFIXME: issuer_CN error[m
[1m Intermediate Bad OCSP[m (exp.) [0;32mOk[m


[1m[4m Testing HTTP header response @ "/" [m

[1m HTTP Status Code           [m  200 OK
[1m HTTP clock skew              [m-13 sec from localtime
[1m Strict Transport Security    [m[1;33mnot offered[m
[1m Public Key Pinning           [m--
[1m Server banner                [mMicrosoft-IIS/10.0
[1m Application banner           [mX-Powered-By: ASP.NET
[1m Cookie(s)                    [m(none issued at "/")
[1m Security headers             [m[0;33m--[m
[1m Reverse Proxy banner         [m--


[1m[4m Testing vulnerabilities [m

[1m Heartbleed[m (CVE-2014-0160)                [1;32mnot vulnerable (OK)[m, no heartbeat extension
[1m CCS[m (CVE-2014-0224)                       [1;32mnot vulnerable (OK)[m
[1m Ticketbleed[m (CVE-2016-9244), experiment.  [1;32mnot vulnerable (OK)[m, no session ticket extension
[1m ROBOT                                     [m[1;32mnot vulnerable (OK)[m
[1m Secure Renegotiation (RFC 5746)           [m[1;32msupported (OK)[m
[1m Secure Client-Initiated Renegotiation     [m[0;32mnot vulnerable (OK)[m -- mitigated (0 successful reneg within 10 in 33s(timeout))
[1m CRIME, TLS [m(CVE-2012-4929)                [0;32mnot vulnerable (OK)[m
[1m BREACH[m (CVE-2013-3587)                    [0;32mno gzip/deflate/compress/br HTTP compression (OK) [m - only supplied "/" tested
[1m POODLE, SSL[m (CVE-2014-3566)               [1;32mnot vulnerable (OK)[m, no SSLv3 support
[1m TLS_FALLBACK_SCSV[m (RFC 7507)              [0;33mDowngrade attack prevention NOT supported[m
[1m SWEET32[m (CVE-2016-2183, CVE-2016-6329)    [1;32mnot vulnerable (OK)[m
[1m FREAK[m (CVE-2015-0204)                     [1;32mnot vulnerable (OK)[m
[1m DROWN[m (CVE-2016-0800, CVE-2016-0703)      [1;32mnot vulnerable on this host and port (OK)[m
                                           make sure you don't use this certificate elsewhere with SSLv2 enabled services, see
                                           https://search.censys.io/search?resource=hosts&virtual_hosts=INCLUDE&q=E1684DDE73DFE41732937D018D588E4CC97C2A74D8A9ED7947BC3E7EDD954A24
[1m LOGJAM[m (CVE-2015-4000), experimental      [0;32mnot vulnerable (OK):[m no DH EXPORT ciphers, no DH key detected with <= TLS 1.2
[1m BEAST[m (CVE-2011-3389)                     TLS1: [1;33mAES256-SHA AES128-SHA [m
                                           [1;33mVULNERABLE[m -- but also supports higher protocols  TLSv1.1 TLSv1.2 (likely mitigated)
[1m LUCKY13[m (CVE-2013-0169), experimental     potentially [1;33mVULNERABLE[m, uses obsolete cipher block chaining ciphers with TLS, see server prefs.
[1m Winshock[m (CVE-2014-6321), experimental    [1;32mnot vulnerable (OK)[m - GCM rollup ciphers found
[1m RC4[m (CVE-2013-2566, CVE-2015-2808)        [0;32mno RC4 ciphers detected (OK)[m


[1m[4m Running client simulations [m[1m[4m(HTTP) [m[1m[4mvia sockets [m

 Browser                      Protocol  Cipher Suite Name (OpenSSL)       Forward Secrecy
------------------------------------------------------------------------------------------------
 Android 7.0 (native)         TLSv1.2   AES256-GCM-SHA384                 No FS
 Android 8.1 (native)         TLSv1.2   AES256-GCM-SHA384                 No FS
 Android 9.0 (native)         TLSv1.2   AES256-GCM-SHA384                 No FS
 Android 10.0 (native)        TLSv1.2   AES256-GCM-SHA384                 No FS
 Android 11/12 (native)       TLSv1.2   AES256-GCM-SHA384                 No FS
 Android 13/14 (native)       TLSv1.2   AES256-GCM-SHA384                 No FS
 Android 15 (native)          TLSv1.2   AES256-GCM-SHA384                 No FS
 Chrome 101 (Win 10)          TLSv1.2   AES256-GCM-SHA384                 No FS
 Chromium 137 (Win 11)        TLSv1.2   AES256-GCM-SHA384                 No FS
 Firefox 100 (Win 10)         TLSv1.2   AES256-GCM-SHA384                 No FS
 Firefox 137 (Win 11)         TLSv1.2   AES256-GCM-SHA384                 No FS
 IE 8 Win 7                   TLSv1.0   AES256-SHA                        No FS
 IE 11 Win 7                  TLSv1.2   AES256-GCM-SHA384                 No FS
 IE 11 Win 8.1                TLSv1.2   AES256-GCM-SHA384                 No FS
 IE 11 Win Phone 8.1          TLSv1.2   AES256-SHA256                     No FS
 IE 11 Win 10                 TLSv1.2   AES256-GCM-SHA384                 No FS
 Edge 15 Win 10               TLSv1.2   AES256-GCM-SHA384                 No FS
 Edge 101 Win 10 21H2         TLSv1.2   AES256-GCM-SHA384                 No FS
 Edge 133 Win 11 23H2         TLSv1.2   AES256-GCM-SHA384                 No FS
 Safari 18.4 (iOS 18.4)       TLSv1.2   AES256-GCM-SHA384                 No FS
 Safari 15.4 (macOS 12.3.1)   TLSv1.2   AES256-GCM-SHA384                 No FS
 Safari 18.4 (macOS 15.4)     TLSv1.2   AES256-GCM-SHA384                 No FS
 Java 7u25                    TLSv1.0   AES128-SHA                        No FS
 Java 8u442 (OpenJDK)         TLSv1.2   AES256-GCM-SHA384                 No FS
 Java 11.0.2 (OpenJDK)        TLSv1.2   AES256-GCM-SHA384                 No FS
 Java 17.0.3 (OpenJDK)        TLSv1.2   AES256-GCM-SHA384                 No FS
 Java 21.0.6 (OpenJDK)        TLSv1.2   AES256-GCM-SHA384                 No FS
 go 1.17.8                    TLSv1.2   AES256-GCM-SHA384                 No FS
 LibreSSL 3.3.6 (macOS)       TLSv1.2   AES256-GCM-SHA384                 No FS
 OpenSSL 1.0.2e               TLSv1.2   AES256-GCM-SHA384                 No FS
 OpenSSL 1.1.1d (Debian)      TLSv1.2   AES256-GCM-SHA384                 No FS
 OpenSSL 3.0.15 (Debian)      TLSv1.2   AES256-GCM-SHA384                 No FS
 OpenSSL 3.5.0 (git)          TLSv1.2   AES256-GCM-SHA384                 No FS
 Apple Mail (16.0)            TLSv1.2   AES256-GCM-SHA384                 No FS
 Thunderbird (91.9)           TLSv1.2   AES256-GCM-SHA384                 No FS


[1m[4m Rating (experimental) [m

[1m Rating specs[m (not complete)  SSL Labs's 'SSL Server Rating Guide' (version 2009r from 2025-05-16)
[1m Specification documentation  [mhttps://github.com/ssllabs/research/wiki/SSL-Server-Rating-Guide
[1m Protocol Support [m(weighted)  95 (28)
[1m Key Exchange [m    (weighted)  90 (27)
[1m Cipher Strength [m (weighted)  90 (36)
[1m Final Score                  [m91
[1m Overall Grade                [m[0;33mB[m
[1m Grade cap reasons            [mGrade capped to B. TLS 1.1 offered
                              Grade capped to
                                B. TLS 1.0 offered
                              Grade capped to
                                B. Forward Secrecy (FS) is not supported
[1m Grade warning                [m[0;33mTLS 1.3 is not supported[m

[7m Done 2026-07-03 09:02:00 [ 100s] -->> 203.223.132.187:443 (tpmlive.tuneprotect.com) <<--[m


