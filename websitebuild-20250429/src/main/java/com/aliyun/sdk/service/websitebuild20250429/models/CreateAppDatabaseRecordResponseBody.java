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
         * <p>The result of creating the site content record.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>No permission to access the target site</p>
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
         * <p>Indicates whether the request was successful. For batch operations, you must also check the processing result of each record.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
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
             * <p>Indicates whether a new record was created.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder created(Boolean created) {
                this.created = created;
                return this;
            }

            /**
             * <p>The record returned by this operation. The fields depend on the target table.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;id&quot;:&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;,&quot;title&quot;:&quot;Recycled paper bag&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;,&quot;revision&quot;:3}</p>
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
