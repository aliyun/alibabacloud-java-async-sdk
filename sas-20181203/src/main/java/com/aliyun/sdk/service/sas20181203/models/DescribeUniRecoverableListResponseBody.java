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
 * {@link DescribeUniRecoverableListResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUniRecoverableListResponseBody</p>
 */
public class DescribeUniRecoverableListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Database")
    private String database;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RecoverableInfoList")
    private java.util.List<RecoverableInfoList> recoverableInfoList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeUniRecoverableListResponseBody(Builder builder) {
        this.count = builder.count;
        this.currentPage = builder.currentPage;
        this.database = builder.database;
        this.pageSize = builder.pageSize;
        this.recoverableInfoList = builder.recoverableInfoList;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUniRecoverableListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return database
     */
    public String getDatabase() {
        return this.database;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return recoverableInfoList
     */
    public java.util.List<RecoverableInfoList> getRecoverableInfoList() {
        return this.recoverableInfoList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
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
        private String database; 
        private Integer pageSize; 
        private java.util.List<RecoverableInfoList> recoverableInfoList; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeUniRecoverableListResponseBody model) {
            this.count = model.count;
            this.currentPage = model.currentPage;
            this.database = model.database;
            this.pageSize = model.pageSize;
            this.recoverableInfoList = model.recoverableInfoList;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The number of recoverable database backup snapshots returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The page number of the current page returned in a paged query during paging.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>msdb</p>
         */
        public Builder database(String database) {
            this.database = database;
            return this;
        }

        /**
         * <p>The number of recoverable database backup snapshots returned per page in a paged query during paging.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The list of recoverable database backup snapshots.</p>
         */
        public Builder recoverableInfoList(java.util.List<RecoverableInfoList> recoverableInfoList) {
            this.recoverableInfoList = recoverableInfoList;
            return this;
        }

        /**
         * <p>The ID of the request. This ID is a unique identifier generated by Alibaba Cloud for the request and can be used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>F35F45B0-5D6B-4238-BE02-A62D0760****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of recoverable database backup snapshots returned.</p>
         * 
         * <strong>example:</strong>
         * <p>23</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeUniRecoverableListResponseBody build() {
            return new DescribeUniRecoverableListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeUniRecoverableListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeUniRecoverableListResponseBody</p>
     */
    public static class RecoverableInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FirstTime")
        private Long firstTime;

        @com.aliyun.core.annotation.NameInMap("LastTime")
        private Long lastTime;

        @com.aliyun.core.annotation.NameInMap("ResetScn")
        private String resetScn;

        @com.aliyun.core.annotation.NameInMap("ResetTime")
        private Long resetTime;

        @com.aliyun.core.annotation.NameInMap("RestoreInfo")
        private String restoreInfo;

        private RecoverableInfoList(Builder builder) {
            this.firstTime = builder.firstTime;
            this.lastTime = builder.lastTime;
            this.resetScn = builder.resetScn;
            this.resetTime = builder.resetTime;
            this.restoreInfo = builder.restoreInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecoverableInfoList create() {
            return builder().build();
        }

        /**
         * @return firstTime
         */
        public Long getFirstTime() {
            return this.firstTime;
        }

        /**
         * @return lastTime
         */
        public Long getLastTime() {
            return this.lastTime;
        }

        /**
         * @return resetScn
         */
        public String getResetScn() {
            return this.resetScn;
        }

        /**
         * @return resetTime
         */
        public Long getResetTime() {
            return this.resetTime;
        }

        /**
         * @return restoreInfo
         */
        public String getRestoreInfo() {
            return this.restoreInfo;
        }

        public static final class Builder {
            private Long firstTime; 
            private Long lastTime; 
            private String resetScn; 
            private Long resetTime; 
            private String restoreInfo; 

            private Builder() {
            } 

            private Builder(RecoverableInfoList model) {
                this.firstTime = model.firstTime;
                this.lastTime = model.lastTime;
                this.resetScn = model.resetScn;
                this.resetTime = model.resetTime;
                this.restoreInfo = model.restoreInfo;
            } 

            /**
             * <p>The timestamp when the backup started. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1671468180000</p>
             */
            public Builder firstTime(Long firstTime) {
                this.firstTime = firstTime;
                return this;
            }

            /**
             * <p>The timestamp of the latest backup. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1671468180000</p>
             */
            public Builder lastTime(Long lastTime) {
                this.lastTime = lastTime;
                return this;
            }

            /**
             * <p>The <strong>reset_scn</strong> value of the selected record for the queried recoverable point in time when you query backups for an Oracle database.</p>
             * 
             * <strong>example:</strong>
             * <p>4529940.0</p>
             */
            public Builder resetScn(String resetScn) {
                this.resetScn = resetScn;
                return this;
            }

            /**
             * <p>The reset_time value of the selected recoverable point-in-time record when you query backups for an Oracle database. The value is in the YYYY-MM-DD HH:mm:ss format.</p>
             * <blockquote>
             * <p>Notice: The actual data type of this field is String.</notice></p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>2021-01-30 08:04:36</p>
             */
            public Builder resetTime(Long resetTime) {
                this.resetTime = resetTime;
                return this;
            }

            /**
             * <p>The database restoration information when the database type is MSSQL. The value is a JSON string that contains the following fields:</p>
             * <ul>
             * <li><strong>name</strong>: the name of the database.</li>
             * <li><strong>files</strong>: the paths of the database files.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>{
             *       &quot;files&quot;: {
             *             &quot;qtc&quot;: &quot;F:\database\qtc.mdf&quot;,
             *             &quot;qtc_log&quot;: &quot;F:\database\qtc_0.ldf&quot;
             *       },
             *       &quot;name&quot;: &quot;qtc&quot;
             * }</p>
             */
            public Builder restoreInfo(String restoreInfo) {
                this.restoreInfo = restoreInfo;
                return this;
            }

            public RecoverableInfoList build() {
                return new RecoverableInfoList(this);
            } 

        } 

    }
}
