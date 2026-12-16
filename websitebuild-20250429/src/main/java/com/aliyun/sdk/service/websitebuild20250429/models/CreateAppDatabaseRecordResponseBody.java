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
 * {@link CreateAppDatabaseRecordResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAppDatabaseRecordResponseBody</p>
 */
public class CreateAppDatabaseRecordResponseBody extends TeaModel {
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

    private CreateAppDatabaseRecordResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAppDatabaseRecordResponseBody create() {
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

        private Builder(CreateAppDatabaseRecordResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * Code.
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * Message.
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Success.
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateAppDatabaseRecordResponseBody build() {
            return new CreateAppDatabaseRecordResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateAppDatabaseRecordResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAppDatabaseRecordResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Created")
        private Boolean created;

        @com.aliyun.core.annotation.NameInMap("Record")
        private java.util.Map<String, ?> record;

        private Data(Builder builder) {
            this.created = builder.created;
            this.record = builder.record;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return created
         */
        public Boolean getCreated() {
            return this.created;
        }

        /**
         * @return record
         */
        public java.util.Map<String, ?> getRecord() {
            return this.record;
        }

        public static final class Builder {
            private Boolean created; 
            private java.util.Map<String, ?> record; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.created = model.created;
                this.record = model.record;
            } 

            /**
             * Created.
             */
            public Builder created(Boolean created) {
                this.created = created;
                return this;
            }

            /**
             * Record.
             */
            public Builder record(java.util.Map<String, ?> record) {
                this.record = record;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
