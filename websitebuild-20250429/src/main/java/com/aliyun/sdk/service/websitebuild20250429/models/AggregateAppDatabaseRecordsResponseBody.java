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
 * {@link AggregateAppDatabaseRecordsResponseBody} extends {@link TeaModel}
 *
 * <p>AggregateAppDatabaseRecordsResponseBody</p>
 */
public class AggregateAppDatabaseRecordsResponseBody extends TeaModel {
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

    private AggregateAppDatabaseRecordsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AggregateAppDatabaseRecordsResponseBody create() {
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

        private Builder(AggregateAppDatabaseRecordsResponseBody model) {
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
         * <p>The aggregation results of the site content records.</p>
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

        public AggregateAppDatabaseRecordsResponseBody build() {
            return new AggregateAppDatabaseRecordsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link AggregateAppDatabaseRecordsResponseBody} extends {@link TeaModel}
     *
     * <p>AggregateAppDatabaseRecordsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Rows")
        private java.util.List<java.util.Map<String, ?>> rows;

        @com.aliyun.core.annotation.NameInMap("Specs")
        private java.util.List<java.util.Map<String, ?>> specs;

        @com.aliyun.core.annotation.NameInMap("Values")
        private java.util.List<?> values;

        private Data(Builder builder) {
            this.rows = builder.rows;
            this.specs = builder.specs;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return rows
         */
        public java.util.List<java.util.Map<String, ?>> getRows() {
            return this.rows;
        }

        /**
         * @return specs
         */
        public java.util.List<java.util.Map<String, ?>> getSpecs() {
            return this.specs;
        }

        /**
         * @return values
         */
        public java.util.List<?> getValues() {
            return this.values;
        }

        public static final class Builder {
            private java.util.List<java.util.Map<String, ?>> rows; 
            private java.util.List<java.util.Map<String, ?>> specs; 
            private java.util.List<?> values; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.rows = model.rows;
                this.specs = model.specs;
                this.values = model.values;
            } 

            /**
             * <p>The grouping and aggregation results. Each row contains the grouping fields and the metrics named by the Alias parameter.</p>
             */
            public Builder rows(java.util.List<java.util.Map<String, ?>> rows) {
                this.rows = rows;
                return this;
            }

            /**
             * <p>The list of available values summarized by product specification name.</p>
             */
            public Builder specs(java.util.List<java.util.Map<String, ?>> specs) {
                this.specs = specs;
                return this;
            }

            /**
             * <p>The list of distinct values for the specified field.</p>
             */
            public Builder values(java.util.List<?> values) {
                this.values = values;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
