// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link GetRemoteConfigRequest} extends {@link RequestModel}
 *
 * <p>GetRemoteConfigRequest</p>
 */
public class GetRemoteConfigRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RemoteConfigParameter")
    private String remoteConfigParameter;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RemoteConfigType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String remoteConfigType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private Long roleFor;

    private GetRemoteConfigRequest(Builder builder) {
        super(builder);
        this.lang = builder.lang;
        this.regionId = builder.regionId;
        this.remoteConfigParameter = builder.remoteConfigParameter;
        this.remoteConfigType = builder.remoteConfigType;
        this.roleFor = builder.roleFor;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetRemoteConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return remoteConfigParameter
     */
    public String getRemoteConfigParameter() {
        return this.remoteConfigParameter;
    }

    /**
     * @return remoteConfigType
     */
    public String getRemoteConfigType() {
        return this.remoteConfigType;
    }

    /**
     * @return roleFor
     */
    public Long getRoleFor() {
        return this.roleFor;
    }

    public static final class Builder extends Request.Builder<GetRemoteConfigRequest, Builder> {
        private String lang; 
        private String regionId; 
        private String remoteConfigParameter; 
        private String remoteConfigType; 
        private Long roleFor; 

        private Builder() {
            super();
        } 

        private Builder(GetRemoteConfigRequest request) {
            super(request);
            this.lang = request.lang;
            this.regionId = request.regionId;
            this.remoteConfigParameter = request.remoteConfigParameter;
            this.remoteConfigType = request.remoteConfigType;
            this.roleFor = request.roleFor;
        } 

        /**
         * <p>The language of the response message. Set the value to zh for Chinese or en for English. Explicitly specifying this parameter is recommended.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The region where the data management center of Cloud Threat Detection and Response (CTDR) is located. Use cn-hangzhou for the Chinese mainland and ap-southeast-1 for regions outside the Chinese mainland.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The resource query conditions in the format of a JSON object string. When querying oss_buckets, use regionId to specify the OSS region. This parameter can be omitted when querying oss_regions. When querying kafka_topics or s3_buckets, use secretId to specify the ID of the configured credential.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        public Builder remoteConfigParameter(String remoteConfigParameter) {
            this.putBodyParameter("RemoteConfigParameter", remoteConfigParameter);
            this.remoteConfigParameter = remoteConfigParameter;
            return this;
        }

        /**
         * <p>The type of resource to query. For example, set the value to oss_regions to query OSS regions, oss_buckets to query OSS buckets, kafka_topics to query Kafka topics, or s3_buckets to query Amazon S3 buckets.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss_buckets</p>
         */
        public Builder remoteConfigType(String remoteConfigType) {
            this.putBodyParameter("RemoteConfigType", remoteConfigType);
            this.remoteConfigType = remoteConfigType;
            return this;
        }

        /**
         * <p>The UID of the member account specified when the administrator switches to the member account view.</p>
         * 
         * <strong>example:</strong>
         * <p>113091674488****</p>
         */
        public Builder roleFor(Long roleFor) {
            this.putBodyParameter("RoleFor", roleFor);
            this.roleFor = roleFor;
            return this;
        }

        @Override
        public GetRemoteConfigRequest build() {
            return new GetRemoteConfigRequest(this);
        } 

    } 

}
