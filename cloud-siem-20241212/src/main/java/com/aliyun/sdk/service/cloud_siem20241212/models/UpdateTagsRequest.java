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
 * {@link UpdateTagsRequest} extends {@link RequestModel}
 *
 * <p>UpdateTagsRequest</p>
 */
public class UpdateTagsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private Long roleFor;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleType")
    private Integer roleType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.List<String> tags;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TargetRelation")
    private String targetRelation;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TargetType")
    private String targetType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TargetUuid")
    private String targetUuid;

    private UpdateTagsRequest(Builder builder) {
        super(builder);
        this.lang = builder.lang;
        this.regionId = builder.regionId;
        this.remark = builder.remark;
        this.roleFor = builder.roleFor;
        this.roleType = builder.roleType;
        this.tags = builder.tags;
        this.targetRelation = builder.targetRelation;
        this.targetType = builder.targetType;
        this.targetUuid = builder.targetUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTagsRequest create() {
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
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return roleFor
     */
    public Long getRoleFor() {
        return this.roleFor;
    }

    /**
     * @return roleType
     */
    public Integer getRoleType() {
        return this.roleType;
    }

    /**
     * @return tags
     */
    public java.util.List<String> getTags() {
        return this.tags;
    }

    /**
     * @return targetRelation
     */
    public String getTargetRelation() {
        return this.targetRelation;
    }

    /**
     * @return targetType
     */
    public String getTargetType() {
        return this.targetType;
    }

    /**
     * @return targetUuid
     */
    public String getTargetUuid() {
        return this.targetUuid;
    }

    public static final class Builder extends Request.Builder<UpdateTagsRequest, Builder> {
        private String lang; 
        private String regionId; 
        private String remark; 
        private Long roleFor; 
        private Integer roleType; 
        private java.util.List<String> tags; 
        private String targetRelation; 
        private String targetType; 
        private String targetUuid; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTagsRequest request) {
            super(request);
            this.lang = request.lang;
            this.regionId = request.regionId;
            this.remark = request.remark;
            this.roleFor = request.roleFor;
            this.roleType = request.roleType;
            this.tags = request.tags;
            this.targetRelation = request.targetRelation;
            this.targetType = request.targetType;
            this.targetUuid = request.targetUuid;
        } 

        /**
         * <p>The language of the returned message. Set the value to zh for Chinese or en for English. Explicitly specify this parameter.</p>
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
         * <p>The region where the data management center of Cloud Threat Detection and Response (CTDR) is located. Use cn-hangzhou for the Chinese mainland and ap-southeast-1 for regions outside China.</p>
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
         * <p>The remark for this tag update.</p>
         * 
         * <strong>example:</strong>
         * <p>Alert review completed</p>
         */
        public Builder remark(String remark) {
            this.putBodyParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * <p>The UID of the member accounts specified when the administrator switches to the member accounts perspective.</p>
         * 
         * <strong>example:</strong>
         * <p>113091674488****</p>
         */
        public Builder roleFor(Long roleFor) {
            this.putBodyParameter("RoleFor", roleFor);
            this.roleFor = roleFor;
            return this;
        }

        /**
         * <p>The operation perspective. A value of 0 indicates the current account, and a value of 1 indicates all accounts in the enterprise.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder roleType(Integer roleType) {
            this.putBodyParameter("RoleType", roleType);
            this.roleType = roleType;
            return this;
        }

        /**
         * <p>The list of custom tags to be retained after the update. The service removes leading and trailing spaces, empty tags, and duplicates. Passing an empty list clears the custom tags of the target.</p>
         */
        public Builder tags(java.util.List<String> tags) {
            String tagsShrink = shrink(tags, "Tags", "simple");
            this.putBodyParameter("Tags", tagsShrink);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The association information of the target. When updating entity tags, pass a JSON object string containing incident_uuid to specify the incident to which the entity belongs. If the associated incident is missing, the entity tags are not updated.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;incident_uuid&quot;:&quot;85ea4241-798f-4684-a876-65d4f0c3****&quot;}</p>
         */
        public Builder targetRelation(String targetRelation) {
            this.putBodyParameter("TargetRelation", targetRelation);
            this.targetRelation = targetRelation;
            return this;
        }

        /**
         * <p>The object type associated with the label. alert indicates alerting, incident indicates an event, and entity indicates an entity.</p>
         * 
         * <strong>example:</strong>
         * <p>entity</p>
         */
        public Builder targetType(String targetType) {
            this.putBodyParameter("TargetType", targetType);
            this.targetType = targetType;
            return this;
        }

        /**
         * <p>The UUID of the object whose tags are to be updated. Specify the UUID of the alert, incident, or entity based on TargetType.</p>
         * 
         * <strong>example:</strong>
         * <p>a2d7c854df624c2aa5ec7f34a1b3****</p>
         */
        public Builder targetUuid(String targetUuid) {
            this.putBodyParameter("TargetUuid", targetUuid);
            this.targetUuid = targetUuid;
            return this;
        }

        @Override
        public UpdateTagsRequest build() {
            return new UpdateTagsRequest(this);
        } 

    } 

}
