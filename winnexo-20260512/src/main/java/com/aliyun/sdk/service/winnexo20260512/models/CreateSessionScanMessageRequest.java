// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link CreateSessionScanMessageRequest} extends {@link RequestModel}
 *
 * <p>CreateSessionScanMessageRequest</p>
 */
public class CreateSessionScanMessageRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("confirmationTurnId")
    private String confirmationTurnId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("content")
    @com.aliyun.core.annotation.Validation(required = true)
    private String content;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("referenceFileIds")
    private java.util.List<String> referenceFileIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("requestKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("segments")
    private java.util.List<Segments> segments;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("skillCodes")
    private java.util.List<String> skillCodes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("targetSkillCode")
    private String targetSkillCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private CreateSessionScanMessageRequest(Builder builder) {
        super(builder);
        this.appToken = builder.appToken;
        this.confirmationTurnId = builder.confirmationTurnId;
        this.content = builder.content;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.referenceFileIds = builder.referenceFileIds;
        this.requestKey = builder.requestKey;
        this.segments = builder.segments;
        this.skillCodes = builder.skillCodes;
        this.targetSkillCode = builder.targetSkillCode;
        this.taskKey = builder.taskKey;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionScanMessageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appToken
     */
    public String getAppToken() {
        return this.appToken;
    }

    /**
     * @return confirmationTurnId
     */
    public String getConfirmationTurnId() {
        return this.confirmationTurnId;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return opsUserCode
     */
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    /**
     * @return opsUserId
     */
    public String getOpsUserId() {
        return this.opsUserId;
    }

    /**
     * @return referenceFileIds
     */
    public java.util.List<String> getReferenceFileIds() {
        return this.referenceFileIds;
    }

    /**
     * @return requestKey
     */
    public String getRequestKey() {
        return this.requestKey;
    }

    /**
     * @return segments
     */
    public java.util.List<Segments> getSegments() {
        return this.segments;
    }

    /**
     * @return skillCodes
     */
    public java.util.List<String> getSkillCodes() {
        return this.skillCodes;
    }

    /**
     * @return targetSkillCode
     */
    public String getTargetSkillCode() {
        return this.targetSkillCode;
    }

    /**
     * @return taskKey
     */
    public String getTaskKey() {
        return this.taskKey;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<CreateSessionScanMessageRequest, Builder> {
        private String appToken; 
        private String confirmationTurnId; 
        private String content; 
        private String opsUserCode; 
        private String opsUserId; 
        private java.util.List<String> referenceFileIds; 
        private String requestKey; 
        private java.util.List<Segments> segments; 
        private java.util.List<String> skillCodes; 
        private String targetSkillCode; 
        private String taskKey; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(CreateSessionScanMessageRequest request) {
            super(request);
            this.appToken = request.appToken;
            this.confirmationTurnId = request.confirmationTurnId;
            this.content = request.content;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.referenceFileIds = request.referenceFileIds;
            this.requestKey = request.requestKey;
            this.segments = request.segments;
            this.skillCodes = request.skillCodes;
            this.targetSkillCode = request.targetSkillCode;
            this.taskKey = request.taskKey;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The platform application token issued by the console. If this parameter is passed, the operation is executed as the user specified by opsUserId or opsUserCode.</p>
         * 
         * <strong>example:</strong>
         * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        public Builder appToken(String appToken) {
            this.putQueryParameter("appToken", appToken);
            this.appToken = appToken;
            return this;
        }

        /**
         * <p>The ID of the turn from which the candidate originates when confirming a credit skill candidate. You must also pass the target skill code.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-01</p>
         */
        public Builder confirmationTurnId(String confirmationTurnId) {
            this.putBodyParameter("confirmationTurnId", confirmationTurnId);
            this.confirmationTurnId = confirmationTurnId;
            return this;
        }

        /**
         * <p>The text content. This parameter cannot be empty and can contain up to 20,000 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the reasons by position</p>
         */
        public Builder content(String content) {
            this.putBodyParameter("content", content);
            this.content = content;
            return this;
        }

        /**
         * <p>The proxy user identifier, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Pass either this parameter or opsUserId. If both are passed, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder opsUserCode(String opsUserCode) {
            this.putQueryParameter("opsUserCode", opsUserCode);
            this.opsUserCode = opsUserCode;
            return this;
        }

        /**
         * <p>The proxy user identifier, which corresponds to the identifier configured in the application credentials (winnexo_uid, source_uid, or user attribute code). Pass either this parameter or opsUserCode. If both are passed, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder opsUserId(String opsUserId) {
            this.putQueryParameter("opsUserId", opsUserId);
            this.opsUserId = opsUserId;
            return this;
        }

        /**
         * <p>The IDs of accessible reference files. You can specify up to 20 IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;file-01&quot;]</p>
         */
        public Builder referenceFileIds(java.util.List<String> referenceFileIds) {
            String referenceFileIdsShrink = shrink(referenceFileIds, "referenceFileIds", "json");
            this.putBodyParameter("referenceFileIds", referenceFileIdsShrink);
            this.referenceFileIds = referenceFileIds;
            return this;
        }

        /**
         * <p>The idempotency key for the same submission, which must be 1 to 128 characters in length. Use the original value for retries and a new value for new operations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b67af4b4-23e9-4384-8bb1-1199fd2b67c4</p>
         */
        public Builder requestKey(String requestKey) {
            this.putBodyParameter("requestKey", requestKey);
            this.requestKey = requestKey;
            return this;
        }

        /**
         * <p>The ordered text and skill reference segments. You can specify up to 100 segments.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;content&quot;:&quot;Summarize the reasons by position&quot;}]</p>
         */
        public Builder segments(java.util.List<Segments> segments) {
            String segmentsShrink = shrink(segments, "segments", "json");
            this.putBodyParameter("segments", segmentsShrink);
            this.segments = segments;
            return this;
        }

        /**
         * <p>The codes of referenced skills. You can specify up to 20 codes, which must be consistent with the ordered reference segments.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales-report&quot;]</p>
         */
        public Builder skillCodes(java.util.List<String> skillCodes) {
            String skillCodesShrink = shrink(skillCodes, "skillCodes", "json");
            this.putBodyParameter("skillCodes", skillCodesShrink);
            this.skillCodes = skillCodes;
            return this;
        }

        /**
         * <p>The code of the skill to be analyzed. This parameter can be specified only for credit analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-report</p>
         */
        public Builder targetSkillCode(String targetSkillCode) {
            this.putBodyParameter("targetSkillCode", targetSkillCode);
            this.targetSkillCode = targetSkillCode;
            return this;
        }

        /**
         * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SCAN-20261214-0123456789ab</p>
         */
        public Builder taskKey(String taskKey) {
            this.putBodyParameter("taskKey", taskKey);
            this.taskKey = taskKey;
            return this;
        }

        /**
         * <p>The tenant ID. This is a common parameter. If this parameter is not specified, the default tenant of the caller is used.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public CreateSessionScanMessageRequest build() {
            return new CreateSessionScanMessageRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateSessionScanMessageRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanMessageRequest</p>
     */
    public static class Segments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("skillCode")
        private String skillCode;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Segments(Builder builder) {
            this.content = builder.content;
            this.name = builder.name;
            this.skillCode = builder.skillCode;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Segments create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return skillCode
         */
        public String getSkillCode() {
            return this.skillCode;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String content; 
            private String name; 
            private String skillCode; 
            private String type; 

            private Builder() {
            } 

            private Builder(Segments model) {
                this.content = model.content;
                this.name = model.name;
                this.skillCode = model.skillCode;
                this.type = model.type;
            } 

            /**
             * <p>The text content. This parameter cannot be empty and can contain up to 20,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize the reasons by position</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The display name of the skill reference segment.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales Report</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unique code of the skill.</p>
             * 
             * <strong>example:</strong>
             * <p>sales-report</p>
             */
            public Builder skillCode(String skillCode) {
                this.skillCode = skillCode;
                return this;
            }

            /**
             * <p>The type of the reference segment. Valid values: text: text. skill: skill.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Segments build() {
                return new Segments(this);
            } 

        } 

    }
}
