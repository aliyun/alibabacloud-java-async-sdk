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
 * {@link ClearCategoryMountedTablesResponseBody} extends {@link TeaModel}
 *
 * <p>ClearCategoryMountedTablesResponseBody</p>
 */
public class ClearCategoryMountedTablesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ClearCategoryMountedTablesResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ClearCategoryMountedTablesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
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
        private Data data; 
        private String errorCode; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ClearCategoryMountedTablesResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The clearing results.</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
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
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request is successful.</li>
         * <li><strong>false</strong>: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ClearCategoryMountedTablesResponseBody build() {
            return new ClearCategoryMountedTablesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ClearCategoryMountedTablesResponseBody} extends {@link TeaModel}
     *
     * <p>ClearCategoryMountedTablesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CategoryId")
        private Long categoryId;

        @com.aliyun.core.annotation.NameInMap("CategoryName")
        private String categoryName;

        @com.aliyun.core.annotation.NameInMap("ClearedRelationCount")
        private Integer clearedRelationCount;

        @com.aliyun.core.annotation.NameInMap("ClearedTableCount")
        private Integer clearedTableCount;

        @com.aliyun.core.annotation.NameInMap("ClearedTableIds")
        private java.util.List<Long> clearedTableIds;

        @com.aliyun.core.annotation.NameInMap("DryRun")
        private Boolean dryRun;

        @com.aliyun.core.annotation.NameInMap("ScannedCategoryCount")
        private Integer scannedCategoryCount;

        private Data(Builder builder) {
            this.categoryId = builder.categoryId;
            this.categoryName = builder.categoryName;
            this.clearedRelationCount = builder.clearedRelationCount;
            this.clearedTableCount = builder.clearedTableCount;
            this.clearedTableIds = builder.clearedTableIds;
            this.dryRun = builder.dryRun;
            this.scannedCategoryCount = builder.scannedCategoryCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return categoryId
         */
        public Long getCategoryId() {
            return this.categoryId;
        }

        /**
         * @return categoryName
         */
        public String getCategoryName() {
            return this.categoryName;
        }

        /**
         * @return clearedRelationCount
         */
        public Integer getClearedRelationCount() {
            return this.clearedRelationCount;
        }

        /**
         * @return clearedTableCount
         */
        public Integer getClearedTableCount() {
            return this.clearedTableCount;
        }

        /**
         * @return clearedTableIds
         */
        public java.util.List<Long> getClearedTableIds() {
            return this.clearedTableIds;
        }

        /**
         * @return dryRun
         */
        public Boolean getDryRun() {
            return this.dryRun;
        }

        /**
         * @return scannedCategoryCount
         */
        public Integer getScannedCategoryCount() {
            return this.scannedCategoryCount;
        }

        public static final class Builder {
            private Long categoryId; 
            private String categoryName; 
            private Integer clearedRelationCount; 
            private Integer clearedTableCount; 
            private java.util.List<Long> clearedTableIds; 
            private Boolean dryRun; 
            private Integer scannedCategoryCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.categoryId = model.categoryId;
                this.categoryName = model.categoryName;
                this.clearedRelationCount = model.clearedRelationCount;
                this.clearedTableCount = model.clearedTableCount;
                this.clearedTableIds = model.clearedTableIds;
                this.dryRun = model.dryRun;
                this.scannedCategoryCount = model.scannedCategoryCount;
            } 

            /**
             * <p>The ID of the cleared category.</p>
             * 
             * <strong>example:</strong>
             * <p>FC-0F46B2A2E4FA22AF</p>
             */
            public Builder categoryId(Long categoryId) {
                this.categoryId = categoryId;
                return this;
            }

            /**
             * <p>The name of the cleared category.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample category</p>
             */
            public Builder categoryName(String categoryName) {
                this.categoryName = categoryName;
                return this;
            }

            /**
             * <p>The number of mount relationships cleared. If DryRun is set to true, this value indicates the number of mount relationships that will be cleared.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder clearedRelationCount(Integer clearedRelationCount) {
                this.clearedRelationCount = clearedRelationCount;
                return this;
            }

            /**
             * <p>The number of affected tables after deduplication.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder clearedTableCount(Integer clearedTableCount) {
                this.clearedTableCount = clearedTableCount;
                return this;
            }

            /**
             * <p>The sample IDs of the affected tables. A maximum of 200 IDs are returned.</p>
             */
            public Builder clearedTableIds(java.util.List<Long> clearedTableIds) {
                this.clearedTableIds = clearedTableIds;
                return this;
            }

            /**
             * <p>Indicates whether the dry run mode is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>True</p>
             */
            public Builder dryRun(Boolean dryRun) {
                this.dryRun = dryRun;
                return this;
            }

            /**
             * <p>The number of categories scanned in this operation, including the specified category and all its descendant categories.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder scannedCategoryCount(Integer scannedCategoryCount) {
                this.scannedCategoryCount = scannedCategoryCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
