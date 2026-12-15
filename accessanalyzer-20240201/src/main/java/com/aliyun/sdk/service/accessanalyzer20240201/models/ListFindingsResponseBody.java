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
 * {@link ListFindingsResponseBody} extends {@link TeaModel}
 *
 * <p>ListFindingsResponseBody</p>
 */
public class ListFindingsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Findings")
    private java.util.List<Findings> findings;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListFindingsResponseBody(Builder builder) {
        this.findings = builder.findings;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFindingsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return findings
     */
    public java.util.List<Findings> getFindings() {
        return this.findings;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Findings> findings; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListFindingsResponseBody model) {
            this.findings = model.findings;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of findings.</p>
         */
        public Builder findings(java.util.List<Findings> findings) {
            this.findings = findings;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpbmRleCI6IjIifQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListFindingsResponseBody build() {
            return new ListFindingsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListFindingsResponseBody} extends {@link TeaModel}
     *
     * <p>ListFindingsResponseBody</p>
     */
    public static class Findings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnalyzedTime")
        private String analyzedTime;

        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Error")
        private String error;

        @com.aliyun.core.annotation.NameInMap("FindingType")
        private String findingType;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("ResourceArn")
        private String resourceArn;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
        private String resourceOwnerAccount;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdatedTime")
        private String updatedTime;

        private Findings(Builder builder) {
            this.analyzedTime = builder.analyzedTime;
            this.createdTime = builder.createdTime;
            this.error = builder.error;
            this.findingType = builder.findingType;
            this.id = builder.id;
            this.resourceArn = builder.resourceArn;
            this.resourceOwnerAccount = builder.resourceOwnerAccount;
            this.resourceType = builder.resourceType;
            this.status = builder.status;
            this.updatedTime = builder.updatedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Findings create() {
            return builder().build();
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
         * @return findingType
         */
        public String getFindingType() {
            return this.findingType;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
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
            private String analyzedTime; 
            private String createdTime; 
            private String error; 
            private String findingType; 
            private String id; 
            private String resourceArn; 
            private String resourceOwnerAccount; 
            private String resourceType; 
            private String status; 
            private String updatedTime; 

            private Builder() {
            } 

            private Builder(Findings model) {
                this.analyzedTime = model.analyzedTime;
                this.createdTime = model.createdTime;
                this.error = model.error;
                this.findingType = model.findingType;
                this.id = model.id;
                this.resourceArn = model.resourceArn;
                this.resourceOwnerAccount = model.resourceOwnerAccount;
                this.resourceType = model.resourceType;
                this.status = model.status;
                this.updatedTime = model.updatedTime;
            } 

            /**
             * <p>The time when the resource was last analyzed. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-02-15T08:30:00Z</p>
             */
            public Builder analyzedTime(String analyzedTime) {
                this.analyzedTime = analyzedTime;
                return this;
            }

            /**
             * <p>The time when the finding was created. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-02-10T06:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The error message during analysis. This value is empty if no error occurred.</p>
             * 
             * <strong>example:</strong>
             * <p>ACCESS_DENIED</p>
             */
            public Builder error(String error) {
                this.error = error;
                return this;
            }

            /**
             * <p>The type of the finding.</p>
             * 
             * <strong>example:</strong>
             * <p>ExternalAccess</p>
             */
            public Builder findingType(String findingType) {
                this.findingType = findingType;
                return this;
            }

            /**
             * <p>The unique identifier of the finding.</p>
             * 
             * <strong>example:</strong>
             * <p>53218979-82fe-476d-bba5-09879ef24b66</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The Alibaba Cloud Resource Name (ARN) of the analyzed resource.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
             */
            public Builder resourceArn(String resourceArn) {
                this.resourceArn = resourceArn;
                return this;
            }

            /**
             * <p>The account ID that owns the analyzed resource.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890</p>
             */
            public Builder resourceOwnerAccount(String resourceOwnerAccount) {
                this.resourceOwnerAccount = resourceOwnerAccount;
                return this;
            }

            /**
             * <p>The type of the analyzed resource.</p>
             * 
             * <strong>example:</strong>
             * <p>ACS::RAM::Role</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The status of the finding. Valid values:</p>
             * <ul>
             * <li>Active: Active.</li>
             * <li>Resolved: Resolved.</li>
             * <li>Archived: Archived.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the finding was last updated. The time is in ISO 8601 format in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-02-15T08:30:00Z</p>
             */
            public Builder updatedTime(String updatedTime) {
                this.updatedTime = updatedTime;
                return this;
            }

            public Findings build() {
                return new Findings(this);
            } 

        } 

    }
}
