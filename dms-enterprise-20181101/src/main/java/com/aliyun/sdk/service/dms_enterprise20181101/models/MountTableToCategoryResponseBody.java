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
 * {@link MountTableToCategoryResponseBody} extends {@link TeaModel}
 *
 * <p>MountTableToCategoryResponseBody</p>
 */
public class MountTableToCategoryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private MountTableToCategoryResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MountTableToCategoryResponseBody create() {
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

        private Builder(MountTableToCategoryResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The mount result.</p>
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

        public MountTableToCategoryResponseBody build() {
            return new MountTableToCategoryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link MountTableToCategoryResponseBody} extends {@link TeaModel}
     *
     * <p>MountTableToCategoryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CategoryId")
        private Long categoryId;

        @com.aliyun.core.annotation.NameInMap("NewlyMounted")
        private Boolean newlyMounted;

        @com.aliyun.core.annotation.NameInMap("RemovedCategoryIds")
        private java.util.List<Long> removedCategoryIds;

        @com.aliyun.core.annotation.NameInMap("TableId")
        private Long tableId;

        private Data(Builder builder) {
            this.categoryId = builder.categoryId;
            this.newlyMounted = builder.newlyMounted;
            this.removedCategoryIds = builder.removedCategoryIds;
            this.tableId = builder.tableId;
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
         * @return newlyMounted
         */
        public Boolean getNewlyMounted() {
            return this.newlyMounted;
        }

        /**
         * @return removedCategoryIds
         */
        public java.util.List<Long> getRemovedCategoryIds() {
            return this.removedCategoryIds;
        }

        /**
         * @return tableId
         */
        public Long getTableId() {
            return this.tableId;
        }

        public static final class Builder {
            private Long categoryId; 
            private Boolean newlyMounted; 
            private java.util.List<Long> removedCategoryIds; 
            private Long tableId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.categoryId = model.categoryId;
                this.newlyMounted = model.newlyMounted;
                this.removedCategoryIds = model.removedCategoryIds;
                this.tableId = model.tableId;
            } 

            /**
             * <p>The ID of the category to which the table is finally mounted. This parameter is empty if the table is only unmounted and no category parameters are specified.</p>
             * 
             * <strong>example:</strong>
             * <p>FC-0F46B2A2E4FA22AF</p>
             */
            public Builder categoryId(Long categoryId) {
                this.categoryId = categoryId;
                return this;
            }

            /**
             * <p>Indicates whether a new mount relationship is created. A value of false indicates that the relationship between the table and the target category already exists.</p>
             */
            public Builder newlyMounted(Boolean newlyMounted) {
                this.newlyMounted = newlyMounted;
                return this;
            }

            /**
             * <p>The IDs of the original categories from which the table is unmounted in this request. Under single-mount semantics, mounting the table to a new category automatically unmounts it from the old categories.</p>
             */
            public Builder removedCategoryIds(java.util.List<Long> removedCategoryIds) {
                this.removedCategoryIds = removedCategoryIds;
                return this;
            }

            /**
             * <p>The table ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1760934XXX</p>
             */
            public Builder tableId(Long tableId) {
                this.tableId = tableId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
