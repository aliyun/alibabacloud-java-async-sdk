// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link BatchUpdateAppDatabaseRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>BatchUpdateAppDatabaseRecordsResponseBody</p>
 */
public class BatchUpdateAppDatabaseRecordsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private BatchUpdateAppDatabaseRecordsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchUpdateAppDatabaseRecordsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(BatchUpdateAppDatabaseRecordsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>SITE_ACCESS_DENIED</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The results of the batch update of site content records.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>You do not have permissions to access the target site</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>2BF206B1-8ACB-48D1-9578-3BEF56881FC9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful. For batch operations, also check the processing result of each record.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public BatchUpdateAppDatabaseRecordsResponseBody build() {
            return new BatchUpdateAppDatabaseRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BatchUpdateAppDatabaseRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>BatchUpdateAppDatabaseRecordsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AffectedCount")
        private Integer affectedCount;

        @com.aliyun.core.annotation.NameInMap("FailedItems")
        private java.util.List<java.util.Map<String, ?>> failedItems;

        @com.aliyun.core.annotation.NameInMap("UpdatedIds")
        private java.util.List<String> updatedIds;

        private Data(Builder builder) {
            this.affectedCount = builder.affectedCount;
            this.failedItems = builder.failedItems;
            this.updatedIds = builder.updatedIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return affectedCount
         */
        public Integer getAffectedCount() {
            return this.affectedCount;
        }

        /**
         * @return failedItems
         */
        public java.util.List<java.util.Map<String, ?>> getFailedItems() {
            return this.failedItems;
        }

        /**
         * @return updatedIds
         */
        public java.util.List<String> getUpdatedIds() {
            return this.updatedIds;
        }

        public static final class Builder {
            private Integer affectedCount; 
            private java.util.List<java.util.Map<String, ?>> failedItems; 
            private java.util.List<String> updatedIds; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.affectedCount = model.affectedCount;
                this.failedItems = model.failedItems;
                this.updatedIds = model.updatedIds;
            } 

            /**
             * <p>The number of records that were successfully updated.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder affectedCount(Integer affectedCount) {
                this.affectedCount = affectedCount;
                return this;
            }

            /**
             * <p>The list of records that failed to update, including the original sequence number, record identifier, and failure cause.</p>
             */
            public Builder failedItems(java.util.List<java.util.Map<String, ?>> failedItems) {
                this.failedItems = failedItems;
                return this;
            }

            /**
             * <p>The UUIDs of the records that were successfully updated.</p>
             */
            public Builder updatedIds(java.util.List<String> updatedIds) {
                this.updatedIds = updatedIds;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
