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
 * {@link UpdateUploadInstanceTrusteeRequest} extends {@link RequestModel}
 *
 * <p>UpdateUploadInstanceTrusteeRequest</p>
 */
public class UpdateUploadInstanceTrusteeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CertificateId")
    private Long certificateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrusteeFlag")
    private Integer trusteeFlag;

    private UpdateUploadInstanceTrusteeRequest(Builder builder) {
        super(builder);
        this.certificateId = builder.certificateId;
        this.instanceId = builder.instanceId;
        this.name = builder.name;
        this.trusteeFlag = builder.trusteeFlag;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateUploadInstanceTrusteeRequest create() {
        return builder().build();
    }

@Override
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
     * @return trusteeFlag
     */
    public Integer getTrusteeFlag() {
        return this.trusteeFlag;
    }

    public static final class Builder extends Request.Builder<UpdateUploadInstanceTrusteeRequest, Builder> {
        private Long certificateId; 
        private String instanceId; 
        private String name; 
        private Integer trusteeFlag; 

        private Builder() {
            super();
        } 

        private Builder(UpdateUploadInstanceTrusteeRequest request) {
            super(request);
            this.certificateId = request.certificateId;
            this.instanceId = request.instanceId;
            this.name = request.name;
            this.trusteeFlag = request.trusteeFlag;
        } 

        /**
         * <p>The ID of the certificate. You must specify either CertificateId or OrderId. They cannot both be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>18594156</p>
         */
        public Builder certificateId(Long certificateId) {
            this.putQueryParameter("CertificateId", certificateId);
            this.certificateId = certificateId;
            return this;
        }

        /**
         * <p>The ID of the instance. You can obtain the instance ID by purchasing a subscription instance in the Alibaba Cloud Management Console. The format is cas_dv-cn-XXX.</p>
         * 
         * <strong>example:</strong>
         * <p>cas-ivauto-hqito6</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The custom certificate name. The name can be up to 128 characters in length and can contain all types of characters, including letters, digits, and underscores.</p>
         * <blockquote>
         * <p>Certificate names must be unique within the same account.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cert-1</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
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
            this.putQueryParameter("TrusteeFlag", trusteeFlag);
            this.trusteeFlag = trusteeFlag;
            return this;
        }

        @Override
        public UpdateUploadInstanceTrusteeRequest build() {
            return new UpdateUploadInstanceTrusteeRequest(this);
        } 

    } 

}
