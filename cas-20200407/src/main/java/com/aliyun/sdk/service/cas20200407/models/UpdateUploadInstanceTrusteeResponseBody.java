// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cas20200407.models;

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
 * {@link UpdateUploadInstanceTrusteeResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateUploadInstanceTrusteeResponseBody</p>
 */
public class UpdateUploadInstanceTrusteeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Id")
    private Long id;

    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TrusteeFlag")
    private Integer trusteeFlag;

    private UpdateUploadInstanceTrusteeResponseBody(Builder builder) {
        this.id = builder.id;
        this.instanceId = builder.instanceId;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.trusteeFlag = builder.trusteeFlag;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateUploadInstanceTrusteeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return id
     */
    public Long getId() {
        return this.id;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return trusteeFlag
     */
    public Integer getTrusteeFlag() {
        return this.trusteeFlag;
    }

    public static final class Builder {
        private Long id; 
        private String instanceId; 
        private String name; 
        private String requestId; 
        private String status; 
        private Integer trusteeFlag; 

        private Builder() {
        } 

        private Builder(UpdateUploadInstanceTrusteeResponseBody model) {
            this.id = model.id;
            this.instanceId = model.instanceId;
            this.name = model.name;
            this.requestId = model.requestId;
            this.status = model.status;
            this.trusteeFlag = model.trusteeFlag;
        } 

        /**
         * <p>The ID of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>121345</p>
         */
        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The instance ID of the external subordinate CA to be enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>cas-ivauto-hqito6</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The custom certificate name. The name can be up to 128 characters in length and can contain all types of characters, including letters, digits, and underscores.</p>
         * <blockquote>
         * <p>Certificate names must be unique for the same user.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cert_name</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>5890029B-938A-589E-98B9-3DEC7BA7C400</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The operation performed on the CA certificate. The value is fixed as <strong>REVOKE</strong>, which indicates that the CA certificate is revoked and the status of the CA certificate is changed to <strong>REVOKE</strong>.</p>
         * <blockquote>
         * <p>This operation is supported only when the current status of the CA certificate is <strong>ISSUE</strong>. You can call the <a href="https://help.aliyun.com/document_detail/465954.html">DescribeCACertificate</a> operation to query the current status of the CA certificate.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ISSUE</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>Specifies whether hosting is enabled. Valid values:</p>
         * <ul>
         * <li>1: Yes.</li>
         * <li>0: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder trusteeFlag(Integer trusteeFlag) {
            this.trusteeFlag = trusteeFlag;
            return this;
        }

        public UpdateUploadInstanceTrusteeResponseBody build() {
            return new UpdateUploadInstanceTrusteeResponseBody(this);
        } 

    } 

}
