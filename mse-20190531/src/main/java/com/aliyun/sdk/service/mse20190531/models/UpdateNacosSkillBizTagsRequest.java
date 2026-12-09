// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mse20190531.models;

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
 * {@link UpdateNacosSkillBizTagsRequest} extends {@link RequestModel}
 *
 * <p>UpdateNacosSkillBizTagsRequest</p>
 */
public class UpdateNacosSkillBizTagsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizTags")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bizTags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NamespaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespaceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SkillName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String skillName;

    private UpdateNacosSkillBizTagsRequest(Builder builder) {
        super(builder);
        this.bizTags = builder.bizTags;
        this.instanceId = builder.instanceId;
        this.namespaceId = builder.namespaceId;
        this.skillName = builder.skillName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateNacosSkillBizTagsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizTags
     */
    public String getBizTags() {
        return this.bizTags;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return namespaceId
     */
    public String getNamespaceId() {
        return this.namespaceId;
    }

    /**
     * @return skillName
     */
    public String getSkillName() {
        return this.skillName;
    }

    public static final class Builder extends Request.Builder<UpdateNacosSkillBizTagsRequest, Builder> {
        private String bizTags; 
        private String instanceId; 
        private String namespaceId; 
        private String skillName; 

        private Builder() {
            super();
        } 

        private Builder(UpdateNacosSkillBizTagsRequest request) {
            super(request);
            this.bizTags = request.bizTags;
            this.instanceId = request.instanceId;
            this.namespaceId = request.namespaceId;
            this.skillName = request.skillName;
        } 

        /**
         * <p>The JSON array string of business tags.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;cs&quot;,&quot;qa&quot;,&quot;support&quot;]</p>
         */
        public Builder bizTags(String bizTags) {
            this.putQueryParameter("BizTags", bizTags);
            this.bizTags = bizTags;
            return this;
        }

        /**
         * <p>The ID of the Nacos instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mse-cn-0d9example</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The namespace ID of the destination Nacos instance. Explicitly pass public for the default namespace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        public Builder namespaceId(String namespaceId) {
            this.putQueryParameter("NamespaceId", namespaceId);
            this.namespaceId = namespaceId;
            return this;
        }

        /**
         * <p>The name of the skill.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service-skill</p>
         */
        public Builder skillName(String skillName) {
            this.putQueryParameter("SkillName", skillName);
            this.skillName = skillName;
            return this;
        }

        @Override
        public UpdateNacosSkillBizTagsRequest build() {
            return new UpdateNacosSkillBizTagsRequest(this);
        } 

    } 

}
