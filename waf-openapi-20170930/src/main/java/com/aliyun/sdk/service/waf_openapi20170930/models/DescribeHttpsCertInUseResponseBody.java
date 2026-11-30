// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20170930.models;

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
 * {@link DescribeHttpsCertInUseResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeHttpsCertInUseResponseBody</p>
 */
public class DescribeHttpsCertInUseResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CertContent")
    private String certContent;

    @com.aliyun.core.annotation.NameInMap("CertId")
    private String certId;

    @com.aliyun.core.annotation.NameInMap("CertKey")
    private String certKey;

    @com.aliyun.core.annotation.NameInMap("CertName")
    private String certName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeHttpsCertInUseResponseBody(Builder builder) {
        this.certContent = builder.certContent;
        this.certId = builder.certId;
        this.certKey = builder.certKey;
        this.certName = builder.certName;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeHttpsCertInUseResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return certContent
     */
    public String getCertContent() {
        return this.certContent;
    }

    /**
     * @return certId
     */
    public String getCertId() {
        return this.certId;
    }

    /**
     * @return certKey
     */
    public String getCertKey() {
        return this.certKey;
    }

    /**
     * @return certName
     */
    public String getCertName() {
        return this.certName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String certContent; 
        private String certId; 
        private String certKey; 
        private String certName; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeHttpsCertInUseResponseBody model) {
            this.certContent = model.certContent;
            this.certId = model.certId;
            this.certKey = model.certKey;
            this.certName = model.certName;
            this.requestId = model.requestId;
        } 

        /**
         * CertContent.
         */
        public Builder certContent(String certContent) {
            this.certContent = certContent;
            return this;
        }

        /**
         * CertId.
         */
        public Builder certId(String certId) {
            this.certId = certId;
            return this;
        }

        /**
         * CertKey.
         */
        public Builder certKey(String certKey) {
            this.certKey = certKey;
            return this;
        }

        /**
         * CertName.
         */
        public Builder certName(String certName) {
            this.certName = certName;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeHttpsCertInUseResponseBody build() {
            return new DescribeHttpsCertInUseResponseBody(this);
        } 

    } 

}
