// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListUniBackupRecordResponseBody} extends {@link TeaModel}
 *
 * <p>ListUniBackupRecordResponseBody</p>
 */
public class ListUniBackupRecordResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("UniBackupRecordList")
    private java.util.List<UniBackupRecordList> uniBackupRecordList;

    private ListUniBackupRecordResponseBody(Builder builder) {
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
        this.uniBackupRecordList = builder.uniBackupRecordList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUniBackupRecordResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return uniBackupRecordList
     */
    public java.util.List<UniBackupRecordList> getUniBackupRecordList() {
        return this.uniBackupRecordList;
    }

    public static final class Builder {
        private PageInfo pageInfo; 
        private String requestId; 
        private java.util.List<UniBackupRecordList> uniBackupRecordList; 

        private Builder() {
        } 

        private Builder(ListUniBackupRecordResponseBody model) {
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
            this.uniBackupRecordList = model.uniBackupRecordList;
        } 

        /**
         * <p>The page information during paging in a paged query.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>09969D2C-4FAD-429E-BFBF-9A60DEF8****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of database backup records.</p>
         * <blockquote>
         * <p>If the list is empty, it indicates that the current account has no anti-ransomware database backup records. Backup records are queried by Security Center from the Hybrid Backup Recovery (HBR) service. If the anti-ransomware feature is not activated or no database backups are created for the server, this field returns an empty array.</p>
         * </blockquote>
         */
        public Builder uniBackupRecordList(java.util.List<UniBackupRecordList> uniBackupRecordList) {
            this.uniBackupRecordList = uniBackupRecordList;
            return this;
        }

        public ListUniBackupRecordResponseBody build() {
            return new ListUniBackupRecordResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListUniBackupRecordResponseBody} extends {@link TeaModel}
     *
     * <p>ListUniBackupRecordResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.count = builder.count;
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer count; 
            private Integer currentPage; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.count = model.count;
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of entries displayed on the current page during paging in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The page number of the current page displayed during paging in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The amount of statistics information displayed per page during paging in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of returned entries.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListUniBackupRecordResponseBody} extends {@link TeaModel}
     *
     * <p>ListUniBackupRecordResponseBody</p>
     */
    public static class UniBackupRecordList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BackupEndTime")
        private Long backupEndTime;

        @com.aliyun.core.annotation.NameInMap("BackupStartTime")
        private Long backupStartTime;

        @com.aliyun.core.annotation.NameInMap("DatabaseName")
        private String databaseName;

        @com.aliyun.core.annotation.NameInMap("DatabaseType")
        private String databaseType;

        @com.aliyun.core.annotation.NameInMap("ErrorMessageList")
        private java.util.List<String> errorMessageList;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("InstanceUuid")
        private String instanceUuid;

        @com.aliyun.core.annotation.NameInMap("InternetIp")
        private String internetIp;

        @com.aliyun.core.annotation.NameInMap("IntranetIp")
        private String intranetIp;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("Subtype")
        private String subtype;

        @com.aliyun.core.annotation.NameInMap("Uuid")
        private String uuid;

        private UniBackupRecordList(Builder builder) {
            this.backupEndTime = builder.backupEndTime;
            this.backupStartTime = builder.backupStartTime;
            this.databaseName = builder.databaseName;
            this.databaseType = builder.databaseType;
            this.errorMessageList = builder.errorMessageList;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.instanceUuid = builder.instanceUuid;
            this.internetIp = builder.internetIp;
            this.intranetIp = builder.intranetIp;
            this.ip = builder.ip;
            this.regionId = builder.regionId;
            this.state = builder.state;
            this.subtype = builder.subtype;
            this.uuid = builder.uuid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UniBackupRecordList create() {
            return builder().build();
        }

        /**
         * @return backupEndTime
         */
        public Long getBackupEndTime() {
            return this.backupEndTime;
        }

        /**
         * @return backupStartTime
         */
        public Long getBackupStartTime() {
            return this.backupStartTime;
        }

        /**
         * @return databaseName
         */
        public String getDatabaseName() {
            return this.databaseName;
        }

        /**
         * @return databaseType
         */
        public String getDatabaseType() {
            return this.databaseType;
        }

        /**
         * @return errorMessageList
         */
        public java.util.List<String> getErrorMessageList() {
            return this.errorMessageList;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return instanceUuid
         */
        public String getInstanceUuid() {
            return this.instanceUuid;
        }

        /**
         * @return internetIp
         */
        public String getInternetIp() {
            return this.internetIp;
        }

        /**
         * @return intranetIp
         */
        public String getIntranetIp() {
            return this.intranetIp;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return subtype
         */
        public String getSubtype() {
            return this.subtype;
        }

        /**
         * @return uuid
         */
        public String getUuid() {
            return this.uuid;
        }

        public static final class Builder {
            private Long backupEndTime; 
            private Long backupStartTime; 
            private String databaseName; 
            private String databaseType; 
            private java.util.List<String> errorMessageList; 
            private String instanceId; 
            private String instanceName; 
            private String instanceUuid; 
            private String internetIp; 
            private String intranetIp; 
            private String ip; 
            private String regionId; 
            private String state; 
            private String subtype; 
            private String uuid; 

            private Builder() {
            } 

            private Builder(UniBackupRecordList model) {
                this.backupEndTime = model.backupEndTime;
                this.backupStartTime = model.backupStartTime;
                this.databaseName = model.databaseName;
                this.databaseType = model.databaseType;
                this.errorMessageList = model.errorMessageList;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.instanceUuid = model.instanceUuid;
                this.internetIp = model.internetIp;
                this.intranetIp = model.intranetIp;
                this.ip = model.ip;
                this.regionId = model.regionId;
                this.state = model.state;
                this.subtype = model.subtype;
                this.uuid = model.uuid;
            } 

            /**
             * <p>The end time of the backup. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1729071307</p>
             */
            public Builder backupEndTime(Long backupEndTime) {
                this.backupEndTime = backupEndTime;
                return this;
            }

            /**
             * <p>The start time of the backup. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1729071306</p>
             */
            public Builder backupStartTime(Long backupStartTime) {
                this.backupStartTime = backupStartTime;
                return this;
            }

            /**
             * <p>The name of the database.</p>
             * 
             * <strong>example:</strong>
             * <p>test_MySQL11</p>
             */
            public Builder databaseName(String databaseName) {
                this.databaseName = databaseName;
                return this;
            }

            /**
             * <p>The database type. Valid values:</p>
             * <ul>
             * <li><strong>MYSQL</strong></li>
             * <li><strong>ORACLE</strong></li>
             * <li><strong>MSSQL</strong></li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>MYSQL</p>
             */
            public Builder databaseType(String databaseType) {
                this.databaseType = databaseType;
                return this;
            }

            /**
             * <p>The list of backup error messages.</p>
             */
            public Builder errorMessageList(java.util.List<String> errorMessageList) {
                this.errorMessageList = errorMessageList;
                return this;
            }

            /**
             * <p>The instance ID of the server.</p>
             * 
             * <strong>example:</strong>
             * <p>i-2zee6ru2t8xbzix6****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The name of the server.</p>
             * 
             * <strong>example:</strong>
             * <p>launch-advisor-20190410</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The unique ID of the database instance on the server.</p>
             * 
             * <strong>example:</strong>
             * <p>18d04f2a496811ef800000163e13****</p>
             */
            public Builder instanceUuid(String instanceUuid) {
                this.instanceUuid = instanceUuid;
                return this;
            }

            /**
             * <p>The public IP address of the server.</p>
             * 
             * <strong>example:</strong>
             * <p>1.1.1.1</p>
             */
            public Builder internetIp(String internetIp) {
                this.internetIp = internetIp;
                return this;
            }

            /**
             * <p>The private IP address of the server.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.1.1</p>
             */
            public Builder intranetIp(String intranetIp) {
                this.intranetIp = intranetIp;
                return this;
            }

            /**
             * <p>The IP address of the server.</p>
             * <blockquote>
             * <p>If a public IP address exists, this value is the public IP address. If no public IP address exists but a private IP address exists, this value is the private IP address.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1.1.1.1</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The region ID of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The backup status. Valid values:</p>
             * <ul>
             * <li><strong>completed</strong>: Successful.</li>
             * <li><strong>error</strong>: Failed.</li>
             * <li><strong>canceled</strong>: Canceled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>completed</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The backup type. Valid values:</p>
             * <ul>
             * <li><em>full</em>: Full backup.</li>
             * <li><em>incremental</em>: Incremental backup.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>full</p>
             */
            public Builder subtype(String subtype) {
                this.subtype = subtype;
                return this;
            }

            /**
             * <p>The UUID of the server.</p>
             * 
             * <strong>example:</strong>
             * <p>5d13e7cf-8074-4ffe-ab3b-1046565a****</p>
             */
            public Builder uuid(String uuid) {
                this.uuid = uuid;
                return this;
            }

            public UniBackupRecordList build() {
                return new UniBackupRecordList(this);
            } 

        } 

    }
}
