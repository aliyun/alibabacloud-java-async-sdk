// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link DescribeCloudDriveGroupsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCloudDriveGroupsResponseBody</p>
 */
public class DescribeCloudDriveGroupsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CloudDriveGroups")
    private java.util.List<CloudDriveGroups> cloudDriveGroups;

    @com.aliyun.core.annotation.NameInMap("Count")
    private Long count;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeCloudDriveGroupsResponseBody(Builder builder) {
        this.cloudDriveGroups = builder.cloudDriveGroups;
        this.count = builder.count;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCloudDriveGroupsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cloudDriveGroups
     */
    public java.util.List<CloudDriveGroups> getCloudDriveGroups() {
        return this.cloudDriveGroups;
    }

    /**
     * @return count
     */
    public Long getCount() {
        return this.count;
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

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private java.util.List<CloudDriveGroups> cloudDriveGroups; 
        private Long count; 
        private String nextToken; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeCloudDriveGroupsResponseBody model) {
            this.cloudDriveGroups = model.cloudDriveGroups;
            this.count = model.count;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The list of team workspaces in the cloud drive.</p>
         */
        public Builder cloudDriveGroups(java.util.List<CloudDriveGroups> cloudDriveGroups) {
            this.cloudDriveGroups = cloudDriveGroups;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The pagination token for the next query. If <code>NextToken</code> is empty, no more results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAV3MpHK1AP0pfERHZN5pu6nmB7qrRFJ8vmttjxPL****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>EF015AE5-B30A-5189-B519-735CEE40****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the operation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeCloudDriveGroupsResponseBody build() {
            return new DescribeCloudDriveGroupsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCloudDriveGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudDriveGroupsResponseBody</p>
     */
    public static class AdminUserInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("EndUserId")
        private String endUserId;

        @com.aliyun.core.annotation.NameInMap("JobNumber")
        private String jobNumber;

        @com.aliyun.core.annotation.NameInMap("NickName")
        private String nickName;

        @com.aliyun.core.annotation.NameInMap("Phone")
        private String phone;

        @com.aliyun.core.annotation.NameInMap("RealNickName")
        private String realNickName;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        private AdminUserInfos(Builder builder) {
            this.email = builder.email;
            this.endUserId = builder.endUserId;
            this.jobNumber = builder.jobNumber;
            this.nickName = builder.nickName;
            this.phone = builder.phone;
            this.realNickName = builder.realNickName;
            this.remark = builder.remark;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdminUserInfos create() {
            return builder().build();
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return endUserId
         */
        public String getEndUserId() {
            return this.endUserId;
        }

        /**
         * @return jobNumber
         */
        public String getJobNumber() {
            return this.jobNumber;
        }

        /**
         * @return nickName
         */
        public String getNickName() {
            return this.nickName;
        }

        /**
         * @return phone
         */
        public String getPhone() {
            return this.phone;
        }

        /**
         * @return realNickName
         */
        public String getRealNickName() {
            return this.realNickName;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        public static final class Builder {
            private String email; 
            private String endUserId; 
            private String jobNumber; 
            private String nickName; 
            private String phone; 
            private String realNickName; 
            private String remark; 

            private Builder() {
            } 

            private Builder(AdminUserInfos model) {
                this.email = model.email;
                this.endUserId = model.endUserId;
                this.jobNumber = model.jobNumber;
                this.nickName = model.nickName;
                this.phone = model.phone;
                this.realNickName = model.realNickName;
                this.remark = model.remark;
            } 

            /**
             * <p>The email address.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:123@aliyun.com">123@aliyun.com</a></p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The username of the administrator. The username may be unreadable if it is imported from a third-party system.</p>
             * 
             * <strong>example:</strong>
             * <p>user01</p>
             */
            public Builder endUserId(String endUserId) {
                this.endUserId = endUserId;
                return this;
            }

            /**
             * <p>The employee ID in DingTalk.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder jobNumber(String jobNumber) {
                this.jobNumber = jobNumber;
                return this;
            }

            /**
             * <p>The nickname of the administrator.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder nickName(String nickName) {
                this.nickName = nickName;
                return this;
            }

            /**
             * <p>The phone number.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678</p>
             */
            public Builder phone(String phone) {
                this.phone = phone;
                return this;
            }

            /**
             * <p>The nickname of the administrator.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder realNickName(String realNickName) {
                this.realNickName = realNickName;
                return this;
            }

            /**
             * <p>The remarks.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhang San</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            public AdminUserInfos build() {
                return new AdminUserInfos(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloudDriveGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudDriveGroupsResponseBody</p>
     */
    public static class CloudDriveGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdminUserIds")
        private String adminUserIds;

        @com.aliyun.core.annotation.NameInMap("AdminUserInfos")
        private java.util.List<AdminUserInfos> adminUserInfos;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("DirectoryId")
        private String directoryId;

        @com.aliyun.core.annotation.NameInMap("DriveId")
        private String driveId;

        @com.aliyun.core.annotation.NameInMap("GroupId")
        private String groupId;

        @com.aliyun.core.annotation.NameInMap("GroupName")
        private String groupName;

        @com.aliyun.core.annotation.NameInMap("OrgId")
        private String orgId;

        @com.aliyun.core.annotation.NameInMap("RecycleBinSize")
        private String recycleBinSize;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TotalSize")
        private Long totalSize;

        @com.aliyun.core.annotation.NameInMap("UsedSize")
        private String usedSize;

        private CloudDriveGroups(Builder builder) {
            this.adminUserIds = builder.adminUserIds;
            this.adminUserInfos = builder.adminUserInfos;
            this.createTime = builder.createTime;
            this.directoryId = builder.directoryId;
            this.driveId = builder.driveId;
            this.groupId = builder.groupId;
            this.groupName = builder.groupName;
            this.orgId = builder.orgId;
            this.recycleBinSize = builder.recycleBinSize;
            this.status = builder.status;
            this.totalSize = builder.totalSize;
            this.usedSize = builder.usedSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloudDriveGroups create() {
            return builder().build();
        }

        /**
         * @return adminUserIds
         */
        public String getAdminUserIds() {
            return this.adminUserIds;
        }

        /**
         * @return adminUserInfos
         */
        public java.util.List<AdminUserInfos> getAdminUserInfos() {
            return this.adminUserInfos;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return directoryId
         */
        public String getDirectoryId() {
            return this.directoryId;
        }

        /**
         * @return driveId
         */
        public String getDriveId() {
            return this.driveId;
        }

        /**
         * @return groupId
         */
        public String getGroupId() {
            return this.groupId;
        }

        /**
         * @return groupName
         */
        public String getGroupName() {
            return this.groupName;
        }

        /**
         * @return orgId
         */
        public String getOrgId() {
            return this.orgId;
        }

        /**
         * @return recycleBinSize
         */
        public String getRecycleBinSize() {
            return this.recycleBinSize;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return totalSize
         */
        public Long getTotalSize() {
            return this.totalSize;
        }

        /**
         * @return usedSize
         */
        public String getUsedSize() {
            return this.usedSize;
        }

        public static final class Builder {
            private String adminUserIds; 
            private java.util.List<AdminUserInfos> adminUserInfos; 
            private String createTime; 
            private String directoryId; 
            private String driveId; 
            private String groupId; 
            private String groupName; 
            private String orgId; 
            private String recycleBinSize; 
            private String status; 
            private Long totalSize; 
            private String usedSize; 

            private Builder() {
            } 

            private Builder(CloudDriveGroups model) {
                this.adminUserIds = model.adminUserIds;
                this.adminUserInfos = model.adminUserInfos;
                this.createTime = model.createTime;
                this.directoryId = model.directoryId;
                this.driveId = model.driveId;
                this.groupId = model.groupId;
                this.groupName = model.groupName;
                this.orgId = model.orgId;
                this.recycleBinSize = model.recycleBinSize;
                this.status = model.status;
                this.totalSize = model.totalSize;
                this.usedSize = model.usedSize;
            } 

            /**
             * <p>The list of team administrators.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;user01&quot;]</p>
             */
            public Builder adminUserIds(String adminUserIds) {
                this.adminUserIds = adminUserIds;
                return this;
            }

            /**
             * <p>The information about the administrators of the team workspace storage management.</p>
             */
            public Builder adminUserInfos(java.util.List<AdminUserInfos> adminUserInfos) {
                this.adminUserInfos = adminUserInfos;
                return this;
            }

            /**
             * <p>The creation time. The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-04-11T07:44:21Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The ID of the office network.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou+dir-959593****</p>
             */
            public Builder directoryId(String directoryId) {
                this.directoryId = directoryId;
                return this;
            }

            /**
             * <p>The ID of the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>sh1234</p>
             */
            public Builder driveId(String driveId) {
                this.driveId = driveId;
                return this;
            }

            /**
             * <p>The ID of the team workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>cg-e70ga4ixp30ur****</p>
             */
            public Builder groupId(String groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * <p>The name of the team workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>Test Team 1</p>
             */
            public Builder groupName(String groupName) {
                this.groupName = groupName;
                return this;
            }

            /**
             * <p>The organization ID of the team.</p>
             * 
             * <strong>example:</strong>
             * <p>org-aliyun-wy-org-id</p>
             */
            public Builder orgId(String orgId) {
                this.orgId = orgId;
                return this;
            }

            /**
             * <p>The size of the recycle bin in the team workspace. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1024000</p>
             */
            public Builder recycleBinSize(String recycleBinSize) {
                this.recycleBinSize = recycleBinSize;
                return this;
            }

            /**
             * <p>The status of the team workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The total capacity of the team workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>5368709120</p>
             */
            public Builder totalSize(Long totalSize) {
                this.totalSize = totalSize;
                return this;
            }

            /**
             * <p>The size of the used space. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1024000000</p>
             */
            public Builder usedSize(String usedSize) {
                this.usedSize = usedSize;
                return this;
            }

            public CloudDriveGroups build() {
                return new CloudDriveGroups(this);
            } 

        } 

    }
}
