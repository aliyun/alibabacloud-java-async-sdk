// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link GetAnalyzedResourceResponseBody} extends {@link TeaModel}
 *
 * <p>GetAnalyzedResourceResponseBody</p>
 */
public class GetAnalyzedResourceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Resource")
    private Resource resource;

    private GetAnalyzedResourceResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.resource = builder.resource;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAnalyzedResourceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resource
     */
    public Resource getResource() {
        return this.resource;
    }

    public static final class Builder {
        private String requestId; 
        private Resource resource; 

        private Builder() {
        } 

        private Builder(GetAnalyzedResourceResponseBody model) {
            this.requestId = model.requestId;
            this.resource = model.resource;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>E50DF194-4173-5ECF-A2C1-EB2BF7C54868</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The details of the analyzed resource.</p>
         */
        public Builder resource(Resource resource) {
            this.resource = resource;
            return this;
        }

        public GetAnalyzedResourceResponseBody build() {
            return new GetAnalyzedResourceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAnalyzedResourceResponseBody} extends {@link TeaModel}
     *
     * <p>GetAnalyzedResourceResponseBody</p>
     */
    public static class Resource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Actions")
        private java.util.List<String> actions;

        @com.aliyun.core.annotation.NameInMap("AnalyzedTime")
        private String analyzedTime;

        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Error")
        private String error;

        @com.aliyun.core.annotation.NameInMap("IsPublic")
        private Boolean isPublic;

        @com.aliyun.core.annotation.NameInMap("ResourceArn")
        private String resourceArn;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
        private String resourceOwnerAccount;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("SourceTypes")
        private java.util.List<String> sourceTypes;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdatedTime")
        private String updatedTime;

        private Resource(Builder builder) {
            this.actions = builder.actions;
            this.analyzedTime = builder.analyzedTime;
            this.createdTime = builder.createdTime;
            this.error = builder.error;
            this.isPublic = builder.isPublic;
            this.resourceArn = builder.resourceArn;
            this.resourceOwnerAccount = builder.resourceOwnerAccount;
            this.resourceType = builder.resourceType;
            this.sourceTypes = builder.sourceTypes;
            this.status = builder.status;
            this.updatedTime = builder.updatedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resource create() {
            return builder().build();
        }

        /**
         * @return actions
         */
        public java.util.List<String> getActions() {
            return this.actions;
        }

        /**
         * @return analyzedTime
         */
        public String getAnalyzedTime() {
            return this.analyzedTime;
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return error
         */
        public String getError() {
            return this.error;
        }

        /**
         * @return isPublic
         */
        public Boolean getIsPublic() {
            return this.isPublic;
        }

        /**
         * @return resourceArn
         */
        public String getResourceArn() {
            return this.resourceArn;
        }

        /**
         * @return resourceOwnerAccount
         */
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return sourceTypes
         */
        public java.util.List<String> getSourceTypes() {
            return this.sourceTypes;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updatedTime
         */
        public String getUpdatedTime() {
            return this.updatedTime;
        }

        public static final class Builder {
            private java.util.List<String> actions; 
            private String analyzedTime; 
            private String createdTime; 
            private String error; 
            private Boolean isPublic; 
            private String resourceArn; 
            private String resourceOwnerAccount; 
            private String resourceType; 
            private java.util.List<String> sourceTypes; 
            private String status; 
            private String updatedTime; 

            private Builder() {
            } 

            private Builder(Resource model) {
                this.actions = model.actions;
                this.analyzedTime = model.analyzedTime;
                this.createdTime = model.createdTime;
                this.error = model.error;
                this.isPublic = model.isPublic;
                this.resourceArn = model.resourceArn;
                this.resourceOwnerAccount = model.resourceOwnerAccount;
                this.resourceType = model.resourceType;
                this.sourceTypes = model.sourceTypes;
                this.status = model.status;
                this.updatedTime = model.updatedTime;
            } 

            /**
             * <p>The list of actions that external principals are allowed to perform on the resource. This parameter is returned only when an external access finding exists for the resource.</p>
             */
            public Builder actions(java.util.List<String> actions) {
                this.actions = actions;
                return this;
            }

            /**
             * <p>The time when the resource was last analyzed. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-19T08:02:36Z</p>
             */
            public Builder analyzedTime(String analyzedTime) {
                this.analyzedTime = analyzedTime;
                return this;
            }

            /**
             * <p>The time when the finding for the resource was created. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18T14:04:55Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The reason for the analysis error, if an error occurred during analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>ACCESS_DENIED</p>
             */
            public Builder error(String error) {
                this.error = error;
                return this;
            }

            /**
             * <p>Indicates whether all external access is allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPublic(Boolean isPublic) {
                this.isPublic = isPublic;
                return this;
            }

            /**
             * <p>The resource ARN.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1944809621972557:role/testrole</p>
             */
            public Builder resourceArn(String resourceArn) {
                this.resourceArn = resourceArn;
                return this;
            }

            /**
             * <p>The ID of the account that owns the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>1944809621972557</p>
             */
            public Builder resourceOwnerAccount(String resourceOwnerAccount) {
                this.resourceOwnerAccount = resourceOwnerAccount;
                return this;
            }

            /**
             * <p>The resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>ACS::RAM::Role</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The exposure paths. This parameter has a value only when the resource type is OSS Bucket.</p>
             */
            public Builder sourceTypes(java.util.List<String> sourceTypes) {
                this.sourceTypes = sourceTypes;
                return this;
            }

            /**
             * <p>The current status of the finding generated from the analyzed resource.</p>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the finding for the resource was updated. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-19T08:02:36Z</p>
             */
            public Builder updatedTime(String updatedTime) {
                this.updatedTime = updatedTime;
                return this;
            }

            public Resource build() {
                return new Resource(this);
            } 

        } 

    }
}
