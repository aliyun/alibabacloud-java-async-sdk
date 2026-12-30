// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam_developerapi20220225.models;

import com.aliyun.sdk.gateway.eiam.dev.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.eiam.dev.models.*;

/**
 * 
 * {@link ListAssumableCloudAccountRolesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAssumableCloudAccountRolesResponseBody</p>
 */
public class ListAssumableCloudAccountRolesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("entities")
    private java.util.List<Entities> entities;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Long totalCount;

    private ListAssumableCloudAccountRolesResponseBody(Builder builder) {
        this.entities = builder.entities;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAssumableCloudAccountRolesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return entities
     */
    public java.util.List<Entities> getEntities() {
        return this.entities;
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Entities> entities; 
        private Long maxResults; 
        private String nextToken; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListAssumableCloudAccountRolesResponseBody model) {
            this.entities = model.entities;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of cloud roles on the current page. An empty array is returned if no matching roles are found.</p>
         */
        public Builder entities(java.util.List<Entities> entities) {
            this.entities = entities;
            return this;
        }

        /**
         * <p>The maximum number of roles to return per page. The actual number of roles returned on the current page is subject to the length of entities.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder maxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. If this field is empty or not returned, it indicates that the last page has been reached.</p>
         * 
         * <strong>example:</strong>
         * <p>NTxxxxxexample</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The total number of records that meet the query conditions. For merged queries, this is the number of deduplicated roles.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAssumableCloudAccountRolesResponseBody build() {
            return new ListAssumableCloudAccountRolesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAssumableCloudAccountRolesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAssumableCloudAccountRolesResponseBody</p>
     */
    public static class Entities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cloudAccountDescription")
        private String cloudAccountDescription;

        @com.aliyun.core.annotation.NameInMap("cloudAccountId")
        private String cloudAccountId;

        @com.aliyun.core.annotation.NameInMap("cloudAccountName")
        private String cloudAccountName;

        @com.aliyun.core.annotation.NameInMap("cloudAccountRoleDescription")
        private String cloudAccountRoleDescription;

        @com.aliyun.core.annotation.NameInMap("cloudAccountRoleExternalId")
        private String cloudAccountRoleExternalId;

        @com.aliyun.core.annotation.NameInMap("cloudAccountRoleId")
        private String cloudAccountRoleId;

        @com.aliyun.core.annotation.NameInMap("cloudAccountRoleName")
        private String cloudAccountRoleName;

        @com.aliyun.core.annotation.NameInMap("cloudAccountVendorType")
        private String cloudAccountVendorType;

        @com.aliyun.core.annotation.NameInMap("cloudPermissionTemplateDescription")
        private String cloudPermissionTemplateDescription;

        @com.aliyun.core.annotation.NameInMap("cloudPermissionTemplateId")
        private String cloudPermissionTemplateId;

        @com.aliyun.core.annotation.NameInMap("cloudPermissionTemplateName")
        private String cloudPermissionTemplateName;

        @com.aliyun.core.annotation.NameInMap("createdByPermissionTemplate")
        private Boolean createdByPermissionTemplate;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Entities(Builder builder) {
            this.cloudAccountDescription = builder.cloudAccountDescription;
            this.cloudAccountId = builder.cloudAccountId;
            this.cloudAccountName = builder.cloudAccountName;
            this.cloudAccountRoleDescription = builder.cloudAccountRoleDescription;
            this.cloudAccountRoleExternalId = builder.cloudAccountRoleExternalId;
            this.cloudAccountRoleId = builder.cloudAccountRoleId;
            this.cloudAccountRoleName = builder.cloudAccountRoleName;
            this.cloudAccountVendorType = builder.cloudAccountVendorType;
            this.cloudPermissionTemplateDescription = builder.cloudPermissionTemplateDescription;
            this.cloudPermissionTemplateId = builder.cloudPermissionTemplateId;
            this.cloudPermissionTemplateName = builder.cloudPermissionTemplateName;
            this.createdByPermissionTemplate = builder.createdByPermissionTemplate;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Entities create() {
            return builder().build();
        }

        /**
         * @return cloudAccountDescription
         */
        public String getCloudAccountDescription() {
            return this.cloudAccountDescription;
        }

        /**
         * @return cloudAccountId
         */
        public String getCloudAccountId() {
            return this.cloudAccountId;
        }

        /**
         * @return cloudAccountName
         */
        public String getCloudAccountName() {
            return this.cloudAccountName;
        }

        /**
         * @return cloudAccountRoleDescription
         */
        public String getCloudAccountRoleDescription() {
            return this.cloudAccountRoleDescription;
        }

        /**
         * @return cloudAccountRoleExternalId
         */
        public String getCloudAccountRoleExternalId() {
            return this.cloudAccountRoleExternalId;
        }

        /**
         * @return cloudAccountRoleId
         */
        public String getCloudAccountRoleId() {
            return this.cloudAccountRoleId;
        }

        /**
         * @return cloudAccountRoleName
         */
        public String getCloudAccountRoleName() {
            return this.cloudAccountRoleName;
        }

        /**
         * @return cloudAccountVendorType
         */
        public String getCloudAccountVendorType() {
            return this.cloudAccountVendorType;
        }

        /**
         * @return cloudPermissionTemplateDescription
         */
        public String getCloudPermissionTemplateDescription() {
            return this.cloudPermissionTemplateDescription;
        }

        /**
         * @return cloudPermissionTemplateId
         */
        public String getCloudPermissionTemplateId() {
            return this.cloudPermissionTemplateId;
        }

        /**
         * @return cloudPermissionTemplateName
         */
        public String getCloudPermissionTemplateName() {
            return this.cloudPermissionTemplateName;
        }

        /**
         * @return createdByPermissionTemplate
         */
        public Boolean getCreatedByPermissionTemplate() {
            return this.createdByPermissionTemplate;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String cloudAccountDescription; 
            private String cloudAccountId; 
            private String cloudAccountName; 
            private String cloudAccountRoleDescription; 
            private String cloudAccountRoleExternalId; 
            private String cloudAccountRoleId; 
            private String cloudAccountRoleName; 
            private String cloudAccountVendorType; 
            private String cloudPermissionTemplateDescription; 
            private String cloudPermissionTemplateId; 
            private String cloudPermissionTemplateName; 
            private Boolean createdByPermissionTemplate; 
            private String status; 

            private Builder() {
            } 

            private Builder(Entities model) {
                this.cloudAccountDescription = model.cloudAccountDescription;
                this.cloudAccountId = model.cloudAccountId;
                this.cloudAccountName = model.cloudAccountName;
                this.cloudAccountRoleDescription = model.cloudAccountRoleDescription;
                this.cloudAccountRoleExternalId = model.cloudAccountRoleExternalId;
                this.cloudAccountRoleId = model.cloudAccountRoleId;
                this.cloudAccountRoleName = model.cloudAccountRoleName;
                this.cloudAccountVendorType = model.cloudAccountVendorType;
                this.cloudPermissionTemplateDescription = model.cloudPermissionTemplateDescription;
                this.cloudPermissionTemplateId = model.cloudPermissionTemplateId;
                this.cloudPermissionTemplateName = model.cloudPermissionTemplateName;
                this.createdByPermissionTemplate = model.createdByPermissionTemplate;
                this.status = model.status;
            } 

            /**
             * <p>The description of the managed cloud account. This field is empty if the description is not configured or obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>Cloud account for the production environment</p>
             */
            public Builder cloudAccountDescription(String cloudAccountDescription) {
                this.cloudAccountDescription = cloudAccountDescription;
                return this;
            }

            /**
             * <p>The ID of the managed cloud account in IDaaS. This is different from the account identifier assigned by the cloud provider.</p>
             * 
             * <strong>example:</strong>
             * <p>ca_01kmegjc11qa1txxxxx</p>
             */
            public Builder cloudAccountId(String cloudAccountId) {
                this.cloudAccountId = cloudAccountId;
                return this;
            }

            /**
             * <p>The name of the managed cloud account configured in IDaaS. This field is empty if the name is not obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>Production account</p>
             */
            public Builder cloudAccountName(String cloudAccountName) {
                this.cloudAccountName = cloudAccountName;
                return this;
            }

            /**
             * <p>The description of the cloud role itself, which is independent of the permission template description. This field is empty if the description is not configured or obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>Read-only role for the production environment</p>
             */
            public Builder cloudAccountRoleDescription(String cloudAccountRoleDescription) {
                this.cloudAccountRoleDescription = cloudAccountRoleDescription;
                return this;
            }

            /**
             * <p>The unique identifier of the role on the cloud provider side. For Alibaba Cloud RAM roles, the role ARN is returned. Pass this value as is when exchanging for temporary access credentials.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::xxx:role/role-test</p>
             */
            public Builder cloudAccountRoleExternalId(String cloudAccountRoleExternalId) {
                this.cloudAccountRoleExternalId = cloudAccountRoleExternalId;
                return this;
            }

            /**
             * <p>The ID of the cloud role in IDaaS. This field is used for deduplication during merged queries.</p>
             * 
             * <strong>example:</strong>
             * <p>carole_01kmek49aqxxxx</p>
             */
            public Builder cloudAccountRoleId(String cloudAccountRoleId) {
                this.cloudAccountRoleId = cloudAccountRoleId;
                return this;
            }

            /**
             * <p>The name of the cloud role.</p>
             * 
             * <strong>example:</strong>
             * <p>role-test</p>
             */
            public Builder cloudAccountRoleName(String cloudAccountRoleName) {
                this.cloudAccountRoleName = cloudAccountRoleName;
                return this;
            }

            /**
             * <p>The cloud provider to which the cloud account belongs. For example, alibaba_cloud indicates Alibaba Cloud, aws indicates AWS, and tencent_cloud indicates Tencent Cloud.</p>
             * 
             * <strong>example:</strong>
             * <p>alibaba_cloud</p>
             */
            public Builder cloudAccountVendorType(String cloudAccountVendorType) {
                this.cloudAccountVendorType = cloudAccountVendorType;
                return this;
            }

            /**
             * <p>The description of the permission template associated with the role. This field is empty if the description is not configured or obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>Allows viewing production environment resources</p>
             */
            public Builder cloudPermissionTemplateDescription(String cloudPermissionTemplateDescription) {
                this.cloudPermissionTemplateDescription = cloudPermissionTemplateDescription;
                return this;
            }

            /**
             * <p>The ID of the permission template associated with the role. This field is empty if no template is associated or the association information is not obtained. An associated template does not mean that the current principal obtained authorization through this template.</p>
             * 
             * <strong>example:</strong>
             * <p>cpt_mkv7rgt4d7i4u7zqtzev2mxxxx</p>
             */
            public Builder cloudPermissionTemplateId(String cloudPermissionTemplateId) {
                this.cloudPermissionTemplateId = cloudPermissionTemplateId;
                return this;
            }

            /**
             * <p>The name of the permission template associated with the role. This field is empty if no template is associated or the name is not obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>Read-only template</p>
             */
            public Builder cloudPermissionTemplateName(String cloudPermissionTemplateName) {
                this.cloudPermissionTemplateName = cloudPermissionTemplateName;
                return this;
            }

            /**
             * <p>Specifies whether the role is created by a permission template. true indicates that the role is created by a template, and false indicates that it is not. If this field is not returned or is empty, the creation method is unknown. This field cannot be used to determine how the current principal obtained the authorization.</p>
             */
            public Builder createdByPermissionTemplate(Boolean createdByPermissionTemplate) {
                this.createdByPermissionTemplate = createdByPermissionTemplate;
                return this;
            }

            /**
             * <p>The status of the cloud role. enabled indicates that the role is enabled, and disabled indicates that the role is disabled. Disabled roles may appear in the list but cannot be used for credential exchange.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Entities build() {
                return new Entities(this);
            } 

        } 

    }
}
