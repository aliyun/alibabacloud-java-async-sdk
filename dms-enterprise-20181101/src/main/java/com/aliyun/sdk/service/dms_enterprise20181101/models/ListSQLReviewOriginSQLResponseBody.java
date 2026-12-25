// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link ListSQLReviewOriginSQLResponseBody} extends {@link TeaModel}
 *
 * <p>ListSQLReviewOriginSQLResponseBody</p>
 */
public class ListSQLReviewOriginSQLResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("OriginSQLList")
    private java.util.List<OriginSQLList> originSQLList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListSQLReviewOriginSQLResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.originSQLList = builder.originSQLList;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSQLReviewOriginSQLResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return originSQLList
     */
    public java.util.List<OriginSQLList> getOriginSQLList() {
        return this.originSQLList;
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

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String errorCode; 
        private String errorMessage; 
        private java.util.List<OriginSQLList> originSQLList; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListSQLReviewOriginSQLResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.originSQLList = model.originSQLList;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned if the API call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The list of parsed SQL statements.</p>
         */
        public Builder originSQLList(java.util.List<OriginSQLList> originSQLList) {
            this.originSQLList = originSQLList;
            return this;
        }

        /**
         * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0A00863F-6366-5583-9B96-891DC8D8F88A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.</li>
         * <li>false: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The number of SQL statements contained in the file.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListSQLReviewOriginSQLResponseBody build() {
            return new ListSQLReviewOriginSQLResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSQLReviewOriginSQLResponseBody} extends {@link TeaModel}
     *
     * <p>ListSQLReviewOriginSQLResponseBody</p>
     */
    public static class OriginSQLList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckStatus")
        private String checkStatus;

        @com.aliyun.core.annotation.NameInMap("CheckedTime")
        private String checkedTime;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private Long fileId;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("ReviewSummary")
        private String reviewSummary;

        @com.aliyun.core.annotation.NameInMap("SQLContent")
        private String SQLContent;

        @com.aliyun.core.annotation.NameInMap("SQLId")
        private Long SQLId;

        @com.aliyun.core.annotation.NameInMap("SQLName")
        private String SQLName;

        @com.aliyun.core.annotation.NameInMap("SQLReviewQueryKey")
        private String SQLReviewQueryKey;

        @com.aliyun.core.annotation.NameInMap("SqlHash")
        private String sqlHash;

        @com.aliyun.core.annotation.NameInMap("StatusDesc")
        private String statusDesc;

        private OriginSQLList(Builder builder) {
            this.checkStatus = builder.checkStatus;
            this.checkedTime = builder.checkedTime;
            this.fileId = builder.fileId;
            this.fileName = builder.fileName;
            this.reviewSummary = builder.reviewSummary;
            this.SQLContent = builder.SQLContent;
            this.SQLId = builder.SQLId;
            this.SQLName = builder.SQLName;
            this.SQLReviewQueryKey = builder.SQLReviewQueryKey;
            this.sqlHash = builder.sqlHash;
            this.statusDesc = builder.statusDesc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OriginSQLList create() {
            return builder().build();
        }

        /**
         * @return checkStatus
         */
        public String getCheckStatus() {
            return this.checkStatus;
        }

        /**
         * @return checkedTime
         */
        public String getCheckedTime() {
            return this.checkedTime;
        }

        /**
         * @return fileId
         */
        public Long getFileId() {
            return this.fileId;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return reviewSummary
         */
        public String getReviewSummary() {
            return this.reviewSummary;
        }

        /**
         * @return SQLContent
         */
        public String getSQLContent() {
            return this.SQLContent;
        }

        /**
         * @return SQLId
         */
        public Long getSQLId() {
            return this.SQLId;
        }

        /**
         * @return SQLName
         */
        public String getSQLName() {
            return this.SQLName;
        }

        /**
         * @return SQLReviewQueryKey
         */
        public String getSQLReviewQueryKey() {
            return this.SQLReviewQueryKey;
        }

        /**
         * @return sqlHash
         */
        public String getSqlHash() {
            return this.sqlHash;
        }

        /**
         * @return statusDesc
         */
        public String getStatusDesc() {
            return this.statusDesc;
        }

        public static final class Builder {
            private String checkStatus; 
            private String checkedTime; 
            private Long fileId; 
            private String fileName; 
            private String reviewSummary; 
            private String SQLContent; 
            private Long SQLId; 
            private String SQLName; 
            private String SQLReviewQueryKey; 
            private String sqlHash; 
            private String statusDesc; 

            private Builder() {
            } 

            private Builder(OriginSQLList model) {
                this.checkStatus = model.checkStatus;
                this.checkedTime = model.checkedTime;
                this.fileId = model.fileId;
                this.fileName = model.fileName;
                this.reviewSummary = model.reviewSummary;
                this.SQLContent = model.SQLContent;
                this.SQLId = model.SQLId;
                this.SQLName = model.SQLName;
                this.SQLReviewQueryKey = model.SQLReviewQueryKey;
                this.sqlHash = model.sqlHash;
                this.statusDesc = model.statusDesc;
            } 

            /**
             * <p>The check result. Valid values:</p>
             * <ul>
             * <li><strong>new</strong>: waiting for analysis</li>
             * <li><strong>unknown</strong>: parsing exception</li>
             * <li><strong>check_not_pass</strong>: check failed</li>
             * <li><strong>check_pass</strong>: check passed</li>
             * <li><strong>force_pass</strong>: manually approved</li>
             * <li><strong>force_not_pass</strong>: manually rejected</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>check_pass</p>
             */
            public Builder checkStatus(String checkStatus) {
                this.checkStatus = checkStatus;
                return this;
            }

            /**
             * <p>The time when the SQL statement was checked.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-06-09 21:07:00</p>
             */
            public Builder checkedTime(String checkedTime) {
                this.checkedTime = checkedTime;
                return this;
            }

            /**
             * <p>The ID of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>858***</p>
             */
            public Builder fileId(Long fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The name of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>test.sql</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The statistics on SQL review optimization suggestions (JSON character string). Valid values:</p>
             * <ul>
             * <li><strong>MUST_IMPROVE</strong>: must be improved</li>
             * <li><strong>POTENTIAL_ISSUE</strong>: potential issue</li>
             * <li><strong>SUGGEST_IMPROVE</strong>: suggested improvement</li>
             * <li><strong>USEDMSTOOLKIT</strong>: use lock-free structure change</li>
             * <li><strong>USEDMSDML_UNLOCK</strong>: use lock-free data change</li>
             * <li><strong>TABLEINDEXSUGGEST</strong>: index recommendation</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>{&quot;SUGGEST_IMPROVE&quot;:2,&quot;POTENTIAL_ISSUE&quot;:1}</p>
             */
            public Builder reviewSummary(String reviewSummary) {
                this.reviewSummary = reviewSummary;
                return this;
            }

            /**
             * <p>The SQL content in the file.</p>
             * 
             * <strong>example:</strong>
             * <p>CREATE TABLE <code>test_sql_review_table</code> (
             *   <code>id</code> bigint(20) unsigned NOT NULL AUTO_INCREMENT,
             *   <code>gmt_create</code> datetime NOT NULL,
             *   <code>name</code> varchar(256) DEFAULT NULL
             * ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;</p>
             */
            public Builder SQLContent(String SQLContent) {
                this.SQLContent = SQLContent;
                return this;
            }

            /**
             * <p>The ID of the SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>1111</p>
             */
            public Builder SQLId(Long SQLId) {
                this.SQLId = SQLId;
                return this;
            }

            /**
             * <p>The name of the SQL statement.</p>
             * 
             * <strong>example:</strong>
             * <p>getByPk</p>
             */
            public Builder SQLName(String SQLName) {
                this.SQLName = SQLName;
                return this;
            }

            /**
             * <p>The key used to query the information about SQL review optimization suggestions. You can call the <a href="https://help.aliyun.com/document_detail/465919.html">GetSQLReviewOptimizeDetail</a> operation based on this key to obtain the details.</p>
             * 
             * <strong>example:</strong>
             * <p>6e9a4bc6867a4174a96b23c8b48b****</p>
             */
            public Builder SQLReviewQueryKey(String SQLReviewQueryKey) {
                this.SQLReviewQueryKey = SQLReviewQueryKey;
                return this;
            }

            /**
             * <p>The value obtained by applying the MD5 hash algorithm to the SQL content.</p>
             * 
             * <strong>example:</strong>
             * <p>c7992dc1b681c6733894aded7834f423</p>
             */
            public Builder sqlHash(String sqlHash) {
                this.sqlHash = sqlHash;
                return this;
            }

            /**
             * <p>The description of the check result.</p>
             * 
             * <strong>example:</strong>
             * <p>Check passed</p>
             */
            public Builder statusDesc(String statusDesc) {
                this.statusDesc = statusDesc;
                return this;
            }

            public OriginSQLList build() {
                return new OriginSQLList(this);
            } 

        } 

    }
}
