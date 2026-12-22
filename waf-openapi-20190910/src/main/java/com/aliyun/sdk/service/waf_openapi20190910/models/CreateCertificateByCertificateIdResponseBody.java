// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link CreateCertificateByCertificateIdResponseBody} extends {@link TeaModel}
 *
 * <p>CreateCertificateByCertificateIdResponseBody</p>
 */
public class CreateCertificateByCertificateIdResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CertificateId")
    private Long certificateId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateCertificateByCertificateIdResponseBody(Builder builder) {
        this.certificateId = builder.certificateId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCertificateByCertificateIdResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return certificateId
     */
    public Long getCertificateId() {
        return this.certificateId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Long certificateId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateCertificateByCertificateIdResponseBody model) {
            this.certificateId = model.certificateId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the added certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>3384669</p>
         */
        public Builder certificateId(Long certificateId) {
            this.certificateId = certificateId;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateCertificateByCertificateIdResponseBody build() {
            return new CreateCertificateByCertificateIdResponseBody(this);
        } 

    } 

}
