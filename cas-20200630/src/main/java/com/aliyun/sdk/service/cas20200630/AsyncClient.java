// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cas20200630;

import com.aliyun.core.utils.SdkAutoCloseable;
import com.aliyun.sdk.service.cas20200630.models.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;

import java.util.concurrent.CompletableFuture;

public interface AsyncClient extends SdkAutoCloseable {

    static DefaultAsyncClientBuilder builder() {
        return new DefaultAsyncClientBuilder();
    }

    static AsyncClient create() {
        return builder().build();
    }

    /**
     * <b>description</b> :
     * <p>This operation queries the number of CA certificates (including root CA certificates and subordinate CA certificates) that you have created.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 10 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of AssignCertificateCount  AssignCertificateCountRequest
     * @return AssignCertificateCountResponse
     */
    CompletableFuture<AssignCertificateCountResponse> assignCertificateCount(AssignCertificateCountRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, you must call <a href="https://help.aliyun.com/document_detail/465962.html">CreateRootCACertificate</a> to create a root CA certificate and call <a href="https://help.aliyun.com/document_detail/465959.html">CreateSubCACertificate</a> to create a subordinate CA certificate. Only subordinate CA certificates can issue client certificates.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 10 queries per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of CreateClientCertificate  CreateClientCertificateRequest
     * @return CreateClientCertificateResponse
     */
    CompletableFuture<CreateClientCertificateResponse> createClientCertificate(CreateClientCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, you must have called <a href="https://help.aliyun.com/document_detail/465962.html">CreateRootCACertificate</a> to create a root CA certificate and called <a href="https://help.aliyun.com/document_detail/465959.html">CreateSubCACertificate</a> to create a sub-CA certificate. Only sub-CA certificates can issue client certificates.</p>
     * <h2>QPS limit</h2>
     * <p>The single-user QPS limit for this operation is 10 calls per second. If the number of calls per second exceeds the limit, throttling is triggered. This may affect your business. Call this operation as appropriate.</p>
     * 
     * @param request the request parameters of CreateClientCertificateWithCsr  CreateClientCertificateWithCsrRequest
     * @return CreateClientCertificateWithCsrResponse
     */
    CompletableFuture<CreateClientCertificateWithCsrResponse> createClientCertificateWithCsr(CreateClientCertificateWithCsrRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this API operation, if the SUB_ROOT CA specified by ParentIdentifier is newly created, you must first call AssignCertificateCount (set the CaIdentifier parameter to the value of ParentIdentifier) to allocate a certificate quota (CertTotalCount) for the CA. Otherwise, the QuotaExceeded error is returned.
     * By default, the certificate subject name is obtained from the CSR to issue the certificate. If a certificate subject name is specified, the certificate subject name in the CSR becomes invalid, and the specified certificate subject name is used to issue the certificate.
     * You must specify key usages or extension key usages based on common scenarios. The following examples show common scenarios:</p>
     * <ul>
     * <li>Server authentication certificate.
     * Key usages: digitalSignature and keyEncipherment.
     * Extended key usage: serverAuth.</li>
     * <li>Client authentication certificate.
     * Key usages: digitalSignature and keyEncipherment.
     * Extended key usage: clientAuth.</li>
     * <li>mTLS mutual authentication certificate.
     * Key usages: digitalSignature and keyEncipherment.
     * Extended key usages: serverAuth and clientAuth.</li>
     * <li>Email signing certificate.
     * Key usages: digitalSignature and contentCommitment.
     * Extended key usage: emailProtection.
     * Note: Compliance CAs are managed by third-party authorities and do not support this API operation.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateCustomCertificate  CreateCustomCertificateRequest
     * @return CreateCustomCertificateResponse
     */
    CompletableFuture<CreateCustomCertificateResponse> createCustomCertificate(CreateCustomCertificateRequest request);

    /**
     * <b>description</b> :
     * <h2>Operation description</h2>
     * <ul>
     * <li>This operation creates an external subordinate CA certificate based on the provided certificate signing request (CSR) and optional API pass-through parameters.</li>
     * <li><code>InstanceId</code> is required and specifies the instance ID of the external subordinate CA to be enabled.</li>
     * <li>The <code>Csr</code> field must contain valid certificate signing request content.</li>
     * <li>The <code>Validity</code> parameter defines the certificate validity period and supports both relative time and absolute time formats.</li>
     * <li>You can use <code>ApiPassthrough</code> to overwrite specific information in the CSR or add additional certificate extensions, such as the subject and extensions.</li>
     * <li>Note: For EndEntity CA certificates, the pathLenConstraint must be set to 0.</li>
     * </ul>
     * 
     * @param request the request parameters of CreateExternalCACertificate  CreateExternalCACertificateRequest
     * @return CreateExternalCACertificateResponse
     */
    CompletableFuture<CreateExternalCACertificateResponse> createExternalCACertificate(CreateExternalCACertificateRequest request);

    /**
     * <b>description</b> :
     * <p>After a client certificate or a server certificate is revoked, the client or server on which the certificate is installed cannot establish HTTPS connections with other devices.
     * After you revoke a client certificate or a server certificate, you can call the <a href="https://help.aliyun.com/document_detail/465981.html">DeleteClientCertificate</a> operation to permanently delete the certificate.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit on this operation is 10 queries per second per user. If the limit is exceeded, API calls are throttled, which may affect your business. Call the operation at a reasonable rate.</p>
     * 
     * @param request the request parameters of CreateRevokeClientCertificate  CreateRevokeClientCertificateRequest
     * @return CreateRevokeClientCertificateResponse
     */
    CompletableFuture<CreateRevokeClientCertificateResponse> createRevokeClientCertificate(CreateRevokeClientCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>This operation creates a self-signed root CA certificate. A root CA certificate is the starting point of the trust chain for private certificates within an enterprise. You can use the root CA certificate to issue subordinate CA certificates only after you create the root CA certificate, and then use the subordinate CA certificates to issue client and server certificates.
     * Before you call this operation, you must purchase a private root CA in the <a href="https://yundun.console.aliyun.com/?p=cas#/pca/rootlist">Certificate Management Service console</a>. Otherwise, the call fails. For more information, see <a href="https://help.aliyun.com/document_detail/208553.html">Purchase a private CA</a>.</p>
     * <h2>Rate limit</h2>
     * <p>The rate limit for a single user is 10 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API at a reasonable rate.</p>
     * 
     * @param request the request parameters of CreateRootCACertificate  CreateRootCACertificateRequest
     * @return CreateRootCACertificateResponse
     */
    CompletableFuture<CreateRootCACertificateResponse> createRootCACertificate(CreateRootCACertificateRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, you must have called <a href="https://help.aliyun.com/document_detail/465962.html">CreateRootCACertificate</a> to create a root CA certificate and called <a href="https://help.aliyun.com/document_detail/465975.html">CreateSubCACertificate</a> to create a subordinate CA certificate. Only subordinate CA certificates can issue server certificates.</p>
     * <h2>QPS limit</h2>
     * <p>The single-user QPS limit for this operation is 10 calls per second. If the limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of CreateServerCertificate  CreateServerCertificateRequest
     * @return CreateServerCertificateResponse
     */
    CompletableFuture<CreateServerCertificateResponse> createServerCertificate(CreateServerCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>Before you call this operation, you must have called <a href="https://help.aliyun.com/document_detail/465962.html">CreateRootCACertificate</a> to create a root CA certificate and called <a href="https://help.aliyun.com/document_detail/465959.html">CreateSubCACertificate</a> to create a sub-CA certificate. Only sub-CA certificates can issue server certificates.</p>
     * <h2>QPS limit</h2>
     * <p>The single-user QPS limit for this operation is 10 calls per second. If the limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of CreateServerCertificateWithCsr  CreateServerCertificateWithCsrRequest
     * @return CreateServerCertificateWithCsrResponse
     */
    CompletableFuture<CreateServerCertificateWithCsrResponse> createServerCertificateWithCsr(CreateServerCertificateWithCsrRequest request);

    /**
     * <b>description</b> :
     * <p>This operation issues a subordinate CA certificate by using an existing root CA certificate. Subordinate CA certificates can be used to issue client and server certificates.
     * Before calling this operation, you must call <a href="https://help.aliyun.com/document_detail/465962.html">CreateRootCACertificate</a> to create a root CA certificate.</p>
     * <h2>QPS limits</h2>
     * <p>The rate limit for a single user is 10 queries per second (QPS). If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable frequency.</p>
     * 
     * @param request the request parameters of CreateSubCACertificate  CreateSubCACertificateRequest
     * @return CreateSubCACertificateResponse
     */
    CompletableFuture<CreateSubCACertificateResponse> createSubCACertificate(CreateSubCACertificateRequest request);

    /**
     * <b>description</b> :
     * <p>Before calling this operation, you must call <a href="https://help.aliyun.com/document_detail/465972.html">CreateRevokeClientCertificate</a> to revoke a client certificate or server certificate.</p>
     * <h2>Rate limit</h2>
     * <p>The rate limit for this operation is 10 calls per second per user. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of DeleteClientCertificate  DeleteClientCertificateRequest
     * @return DeleteClientCertificateResponse
     */
    CompletableFuture<DeleteClientCertificateResponse> deleteClientCertificate(DeleteClientCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of a single root CA certificate or subordinate CA certificate by using the unique identifier of the certificate. The details include the serial number, subject information, and certificate content of the CA certificate.
     * Before you call this operation, you must call the <a href="https://help.aliyun.com/document_detail/465962.html">CreateRootCACertificate</a> operation to create a root CA certificate and call the <a href="https://help.aliyun.com/document_detail/465959.html">CreateSubCACertificate</a> operation to create a subordinate CA certificate.</p>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit on this operation is 10 requests per second per user. If the number of requests per second exceeds the limit, throttling is triggered, which may affect your business. Call this operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeCACertificate  DescribeCACertificateRequest
     * @return DescribeCACertificateResponse
     */
    CompletableFuture<DescribeCACertificateResponse> describeCACertificate(DescribeCACertificateRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the number of CA certificates that you have created, including root CA certificates and subordinate CA certificates.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user for this API is 10. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of DescribeCACertificateCount  DescribeCACertificateCountRequest
     * @return DescribeCACertificateCountResponse
     */
    CompletableFuture<DescribeCACertificateCountResponse> describeCACertificateCount(DescribeCACertificateCountRequest request);

    /**
     * <b>description</b> :
     * <p>This operation supports paging and paged query to retrieve the details of all CA certificates (including root and subordinate CA certificates) that you have created. The details include the unique identifier, serial number, subject information, and certificate content of the CA certificates.</p>
     * <h2>QPS limits</h2>
     * <p>The queries per second (QPS) limit per user is 10. If the limit is exceeded, API invocations are throttled, which may affect your services. Invoke the API at a reasonable frequency.</p>
     * 
     * @param request the request parameters of DescribeCACertificateList  DescribeCACertificateListRequest
     * @return DescribeCACertificateListResponse
     */
    CompletableFuture<DescribeCACertificateListResponse> describeCACertificateList(DescribeCACertificateListRequest request);

    /**
     * <b>description</b> :
     * <p>This operation applies only to certificates issued based on a system-generated certificate signing request (CSR). It is used to retrieve the private key (in encrypted format) of a client certificate or server certificate. Before you call this operation, you must call one of the following operations to issue a client certificate or server certificate:</p>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/465967.html">CreateClientCertificate</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/465975.html">CreateServerCertificate</a>
     * To ensure the security of the private key during transmission, this operation encrypts the private key by using a private key password (an encryption string) that you specify, and returns the encrypted private key. After you obtain the private key in encrypted format, you can decrypt the private key by using one of the following methods:</li>
     * <li>If the encryption algorithm of the certificate is RSA, run the <code>openssl rsa -in &lt;Encrypted private key file&gt; -passin pass:&lt;Private key password&gt; -out &lt;Decrypted private key file&gt;</code> command on a computer where <a href="https://www.openssl.org/source/">OpenSSL</a> or <a href="https://github.com/BabaSSL/BabaSSL">BabaSSL</a> is installed to decrypt the private key.</li>
     * <li>If the encryption algorithm of the certificate is ECC, run the <code>openssl ec -in &lt;Encrypted private key file&gt; -passin pass:&lt;Private key password&gt; -out &lt;Decrypted private key file&gt;</code> command on a computer where <a href="https://www.openssl.org/source/">OpenSSL</a> or <a href="https://github.com/BabaSSL/BabaSSL">BabaSSL</a> is installed to decrypt the private key.</li>
     * <li>If the encryption algorithm of the certificate is SM2, run the <code>openssl ec -in &lt;Encrypted private key file&gt; -passin pass:&lt;Private key password&gt; -out &lt;Decrypted private key file&gt;</code> command on a computer where <a href="https://github.com/BabaSSL/BabaSSL">BabaSSL</a> is installed to decrypt the private key.<blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/465985.html">DescribeClientCertificate</a> operation to query the encryption algorithm type of the client certificate or server certificate.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit on this operation is 10 per user. If the limit is exceeded, API calls are throttled, which may affect your business. Call this operation as needed.</p>
     * 
     * @param request the request parameters of DescribeCertificatePrivateKey  DescribeCertificatePrivateKeyRequest
     * @return DescribeCertificatePrivateKeyResponse
     */
    CompletableFuture<DescribeCertificatePrivateKeyResponse> describeCertificatePrivateKey(DescribeCertificatePrivateKeyRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the details of a single client certificate or server certificate by using the unique identifier of the certificate. The details include the serial number, subject information, content, and status of the certificate.
     * Before you call this operation, you must create a client certificate or a server certificate.
     * For more information about how to call an API operation to create a client certificate, see:</p>
     * <ul>
     * <li><a href="https://help.aliyun.com/document_detail/465967.html">CreateClientCertificate</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/465970.html">CreateClientCertificateWithCsr</a>
     * For more information about how to call an API operation to create a server certificate, see:</li>
     * <li><a href="https://help.aliyun.com/document_detail/465975.html">CreateServerCertificate</a></li>
     * <li><a href="https://help.aliyun.com/document_detail/465979.html">CreateServerCertificateWithCsr</a></li>
     * </ul>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user is 10. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation at a reasonable rate.</p>
     * 
     * @param request the request parameters of DescribeClientCertificate  DescribeClientCertificateRequest
     * @return DescribeClientCertificateResponse
     */
    CompletableFuture<DescribeClientCertificateResponse> describeClientCertificate(DescribeClientCertificateRequest request);

    /**
     * @deprecated OpenAPI DescribeClientCertificateForSerialNumber is deprecated, please use cas::2020-06-30::DescribeClientCertificate instead.  * @description # Usage notes
     * This operation queries the details of one or more client certificates or server certificates by serial number, such as the serial number, subject information, content, and status of the certificates.
     * Before you call this operation, make sure that you have created a client certificate or a server certificate.
     * For more information about how to call an API operation to create a client certificate, see:
     * - [CreateClientCertificate](https://help.aliyun.com/document_detail/330873.html)
     * - [CreateClientCertificateWithCsr](https://help.aliyun.com/document_detail/330875.html)
     * For more information about how to call an API operation to create a server certificate, see:
     * - [CreateServerCertificate](https://help.aliyun.com/document_detail/330877.html)
     * - [CreateServerCertificateWithCsr](https://help.aliyun.com/document_detail/330878.html)
     * # QPS limit
     * The QPS limit on this operation is 10 queries per second per account. If the number of queries per second exceeds the limit, throttling is triggered, which may affect your business. Call this operation as needed.
     * 
     * @param request the request parameters of DescribeClientCertificateForSerialNumber  DescribeClientCertificateForSerialNumberRequest
     * @return DescribeClientCertificateForSerialNumberResponse
     */
    @Deprecated
    CompletableFuture<DescribeClientCertificateForSerialNumberResponse> describeClientCertificateForSerialNumber(DescribeClientCertificateForSerialNumberRequest request);

    /**
     * <b>description</b> :
     * <p>This operation allows you to query the status of client certificates or server certificates in batches by their unique identifiers. For example, you can check whether a certificate has been revoked.</p>
     * <h2>QPS limit</h2>
     * <p>The single-user QPS limit for this operation is 10 calls per second. If this limit is exceeded, the API call is throttled, which may affect your business. Call this operation appropriately.</p>
     * 
     * @param request the request parameters of DescribeClientCertificateStatus  DescribeClientCertificateStatusRequest
     * @return DescribeClientCertificateStatusResponse
     */
    CompletableFuture<DescribeClientCertificateStatusResponse> describeClientCertificateStatus(DescribeClientCertificateStatusRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the status of client certificates or server certificates in batches by certificate serial number, such as whether a certificate has been revoked.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 10 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation as needed.</p>
     * 
     * @param request the request parameters of DescribeClientCertificateStatusForSerialNumber  DescribeClientCertificateStatusForSerialNumberRequest
     * @return DescribeClientCertificateStatusForSerialNumberResponse
     */
    CompletableFuture<DescribeClientCertificateStatusForSerialNumberResponse> describeClientCertificateStatusForSerialNumber(DescribeClientCertificateStatusForSerialNumberRequest request);

    /**
     * <b>description</b> :
     * <p>This operation performs a paged query to retrieve the details of all CA certificates that you have created, including root CA certificates and subordinate CA certificates. The queried information includes the unique identifier, serial number, subject information, and certificate content of the CA certificates. The paging feature is supported.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user for this operation is 10 calls per second. If the limit is exceeded when you call the API, throttling is applied, which may affect your services. Always call the API at a reasonable rate.</p>
     * 
     * @param request the request parameters of DescribePcaAndExternalCACertificateList  DescribePcaAndExternalCACertificateListRequest
     * @return DescribePcaAndExternalCACertificateListResponse
     */
    CompletableFuture<DescribePcaAndExternalCACertificateListResponse> describePcaAndExternalCACertificateList(DescribePcaAndExternalCACertificateListRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the status information of a private CA instance that you purchased from the SSL Certificate Service console by using the ID of the private CA instance. The status information includes the status of the CA instance, the number of certificates contained, and the number of certificates that have been issued.
     * Before you invoke this operation, you must purchase a private CA from the <a href="https://yundun.console.aliyun.com/?p=cas#/pca/rootlist">Digital Certificate Management Service console</a>. For more information, see <a href="https://help.aliyun.com/document_detail/208553.html">Purchase a private CA</a>.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 10 invocations per second. If the limit is exceeded, API invocations will be throttled, which may affect your business. Invoke the operation at a reasonable rate.</p>
     * 
     * @param request the request parameters of GetCAInstanceStatus  GetCAInstanceStatusRequest
     * @return GetCAInstanceStatusResponse
     */
    CompletableFuture<GetCAInstanceStatusResponse> getCAInstanceStatus(GetCAInstanceStatusRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the status information of a private CA instance that you purchased in the SSL Certificate Service console by using the ID of the private CA instance. The status information includes the status of the CA instance, the total number of certificates, and the number of issued certificates.
     * Before you invoke this operation, you must purchase a private CA in the <a href="https://yundun.console.aliyun.com/?p=cas#/pca/rootlist">Digital Certificate Management Service console</a>. For more information, see <a href="https://help.aliyun.com/document_detail/208553.html">Purchase a private CA</a>.</p>
     * <h2>QPS limit</h2>
     * <p>The queries-per-second (QPS) limit for a single user is 10 invocations per second. If the limit is exceeded, API invocations are throttled, which may affect your services. Invoke the API at a reasonable rate.</p>
     * 
     * @param request the request parameters of GetCaInstanceCrlAddress  GetCaInstanceCrlAddressRequest
     * @return GetCaInstanceCrlAddressResponse
     */
    CompletableFuture<GetCaInstanceCrlAddressResponse> getCaInstanceCrlAddress(GetCaInstanceCrlAddressRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the status information of a private CA instance purchased through the SSL Certificate Service console by using the ID of the private CA instance. The information includes the status of the CA instance, the number of certificates it contains, and the number of certificates that have been issued.
     * Before you call this operation, you must purchase a private CA through the <a href="https://yundun.console.aliyun.com/?p=cas#/pca/rootlist">Certificate Management Service console</a>. For more information, see <a href="https://help.aliyun.com/document_detail/208553.html">Purchase a private CA</a>.</p>
     * <h2>Rate limit</h2>
     * <p>The rate limit for this operation is 10 queries per second (QPS) per user. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of ListAllEndEntityInstance  ListAllEndEntityInstanceRequest
     * @return ListAllEndEntityInstanceResponse
     */
    CompletableFuture<ListAllEndEntityInstanceResponse> listAllEndEntityInstance(ListAllEndEntityInstanceRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the operation logs of CA certificates, including root CA certificates and subordinate CA certificates, such as CA certificate creation logs and status modification logs.
     * The rate limit for this operation is 10 queries per second (QPS) per user. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of ListCACertificateLog  ListCACertificateLogRequest
     * @return ListCACertificateLogResponse
     */
    CompletableFuture<ListCACertificateLogResponse> listCACertificateLog(ListCACertificateLogRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries a list of certificates. If you need to query certificates issued by a specific intermediate CA but do not have the unique identifier of the CA certificate, you can first call <a href="https://help.aliyun.com/document_detail/465957.html">DescribeCACertificateList</a> to query the identifier and pass the returned Identifier as ParentIdentifier.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user is 10 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of ListCert  ListCertRequest
     * @return ListCertResponse
     */
    CompletableFuture<ListCertResponse> listCert(ListCertRequest request);

    /**
     * <b>description</b> :
     * <p>This operation performs a paged query to retrieve the details of all client certificates and server certificates that you have created, such as the unique identifier, serial number, subject information, content, and status of the certificates.</p>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit per user is 10. If the limit is exceeded, API calls are throttled, which may affect your services. Call the API at a reasonable frequency.</p>
     * 
     * @param request the request parameters of ListClientCertificate  ListClientCertificateRequest
     * @return ListClientCertificateResponse
     */
    CompletableFuture<ListClientCertificateResponse> listClientCertificate(ListClientCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the list of CA certificates, including root CA certificates and subordinate CA certificates.
     * The queries per second (QPS) limit for a single user is 10. If the limit is exceeded, API calls are throttled, which may affect your services. Call this operation as needed.</p>
     * 
     * @param request the request parameters of ListPcaCaCertificate  ListPcaCaCertificateRequest
     * @return ListPcaCaCertificateResponse
     */
    CompletableFuture<ListPcaCaCertificateResponse> listPcaCaCertificate(ListPcaCaCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the details of all revoked client certificates and server certificates by page, such as the unique identifier, serial number, and revocation date of a certificate.</p>
     * <h2>Rate limit</h2>
     * <p>The rate limit for this operation is 10 queries per second (QPS) per user. If the limit is exceeded, API invocations are throttled, which may affect your services. Invoke this operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of ListRevokeCertificate  ListRevokeCertificateRequest
     * @return ListRevokeCertificateResponse
     */
    CompletableFuture<ListRevokeCertificateResponse> listRevokeCertificate(ListRevokeCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>Queries the status information of a private certificate authority (CA) instance that you purchased through the SSL Certificate Service console by using the ID of the private CA instance. The status information includes the status of the CA instance, the number of certificates included, and the number of issued certificates.
     * Before you invoke this operation, you must purchase a private CA in the <a href="https://yundun.console.aliyun.com/?p=cas#/pca/rootlist">Digital Certificate Management Service console</a>. For more information, see <a href="https://help.aliyun.com/document_detail/208553.html">Purchase a private CA</a>.</p>
     * <h2>QPS limit</h2>
     * <p>The queries per second (QPS) limit for a single user is 10 invocations per second. If the limit is exceeded, API invocations are throttled, which may affect your business. Invoke the API at a reasonable rate.</p>
     * 
     * @param request the request parameters of ListTagResources  ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    CompletableFuture<ListTagResourcesResponse> listTagResources(ListTagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the status information of a private CA instance that you purchased from the SSL Certificate Service console by using the ID of the private CA instance. The information includes the status of the CA instance, the total number of certificates, and the number of issued certificates.
     * Before you invoke this operation, you must purchase a private CA from the <a href="https://yundun.console.aliyun.com/?p=cas#/pca/rootlist">Digital Certificate Management Service console</a>. For more information, see <a href="https://help.aliyun.com/document_detail/208553.html">Purchase a private CA</a>.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 10 invocations per second. If the limit is exceeded, API invocations are throttled, which may affect your business. Invoke API operations at a reasonable rate.</p>
     * 
     * @param request the request parameters of MoveResourceGroup  MoveResourceGroupRequest
     * @return MoveResourceGroupResponse
     */
    CompletableFuture<MoveResourceGroupResponse> moveResourceGroup(MoveResourceGroupRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the status information of a private CA instance that you purchased in the SSL Certificate service console by using the ID of the private CA instance. The status information includes the status of the CA instance, the number of certificates contained, and the number of issued certificates.
     * Before you invoke this operation, you must purchase a private CA in the <a href="https://yundun.console.aliyun.com/?p=cas#/pca/rootlist">Digital Certificate Management Service console</a>. For more information, see <a href="https://help.aliyun.com/document_detail/208553.html">Purchase a private CA</a>.</p>
     * <h2>Rate limit</h2>
     * <p>The rate limit for this operation is 10 invocations per second per user. Exceeding this limit triggers throttling, which may affect your services. Invoke this operation as needed.</p>
     * 
     * @param request the request parameters of TagResources  TagResourcesRequest
     * @return TagResourcesResponse
     */
    CompletableFuture<TagResourcesResponse> tagResources(TagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>This operation queries the status information of a private CA instance purchased through the SSL Certificate Service console by using the ID of the private CA instance. The information includes the status of the CA instance, the number of certificates contained, and the number of issued certificates.
     * Before you call this operation, you must purchase a private CA through the <a href="https://yundun.console.aliyun.com/?p=cas#/pca/rootlist">Digital Certificate Management Service console</a>. For more information, see <a href="https://help.aliyun.com/document_detail/208553.html">Purchase a private CA</a>.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit for a single user is 10 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Call the operation at a reasonable rate.</p>
     * 
     * @param request the request parameters of UntagResources  UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    CompletableFuture<UntagResourcesResponse> untagResources(UntagResourcesRequest request);

    /**
     * <b>description</b> :
     * <p>After a CA certificate is created, its default status is issued. You can call this operation to change the status of the CA certificate from issued to revoked. In the issued status, the CA certificate can be used to issue certificates. In the revoked status, the CA certificate cannot be used to issue certificates, and the certificates issued by this CA certificate also become invalid.
     * Before you call this operation, you must call <a href="https://help.aliyun.com/document_detail/465962.html">CreateRootCACertificate</a> to create a root CA certificate or call <a href="https://help.aliyun.com/document_detail/465959.html">CreateSubCACertificate</a> to create a subordinate CA certificate.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit per user for this operation is 10 calls per second. If the limit is exceeded, API calls are throttled, which may affect your services. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of UpdateCACertificateStatus  UpdateCACertificateStatusRequest
     * @return UpdateCACertificateStatusResponse
     */
    CompletableFuture<UpdateCACertificateStatusResponse> updateCACertificateStatus(UpdateCACertificateStatusRequest request);

    /**
     * <b>description</b> :
     * <p>After a CA certificate is created, it is in the normal issuance state by default. You can call this operation to change the state of the CA certificate from normal issuance to revoked. In the normal issuance state, the CA certificate can be used to issue certificates. In the revoked state, the CA certificate cannot be used to issue certificates, and the certificates issued by this CA certificate also become invalid.
     * Before calling this operation, you must call <a href="https://help.aliyun.com/document_detail/465962.html">CreateRootCACertificate</a> to create a root CA certificate and call <a href="https://help.aliyun.com/document_detail/465959.html">CreateSubCACertificate</a> to create a subordinate CA certificate.</p>
     * <h2>QPS limit</h2>
     * <p>The QPS limit for a single user is 10 calls per second. If the limit is exceeded, API calls are throttled, which may affect your business. Make API calls at a reasonable rate.</p>
     * 
     * @param request the request parameters of UpdatePcaCertificate  UpdatePcaCertificateRequest
     * @return UpdatePcaCertificateResponse
     */
    CompletableFuture<UpdatePcaCertificateResponse> updatePcaCertificate(UpdatePcaCertificateRequest request);

    /**
     * <b>description</b> :
     * <p>This operation is typically used to upload PCA certificates to the certificate repository.</p>
     * <h2>QPS limits</h2>
     * <p>The QPS limit per user is 10 calls per second. If this limit is exceeded, API calls are throttled, which may affect your services. Call the operation at a reasonable frequency.</p>
     * 
     * @param request the request parameters of UploadPcaCertToCas  UploadPcaCertToCasRequest
     * @return UploadPcaCertToCasResponse
     */
    CompletableFuture<UploadPcaCertToCasResponse> uploadPcaCertToCas(UploadPcaCertToCasRequest request);

}
