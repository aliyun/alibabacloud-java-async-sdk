// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetFunctionInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetFunctionInfoResponseBody</p>
 */
public class GetFunctionInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetFunctionInfoResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFunctionInfoResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetFunctionInfoResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The metadata of the objective function.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID of the call. You can use this ID to query request logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetFunctionInfoResponseBody build() {
            return new GetFunctionInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetFunctionInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetFunctionInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("class")
        private String _class;

        @com.aliyun.core.annotation.NameInMap("creationTime")
        private Long creationTime;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("resources")
        private String resources;

        @com.aliyun.core.annotation.NameInMap("schema")
        private String schema;

        private Data(Builder builder) {
            this._class = builder._class;
            this.creationTime = builder.creationTime;
            this.displayName = builder.displayName;
            this.name = builder.name;
            this.owner = builder.owner;
            this.resources = builder.resources;
            this.schema = builder.schema;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return _class
         */
        public String get_class() {
            return this._class;
        }

        /**
         * @return creationTime
         */
        public Long getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return resources
         */
        public String getResources() {
            return this.resources;
        }

        /**
         * @return schema
         */
        public String getSchema() {
            return this.schema;
        }

        public static final class Builder {
            private String _class; 
            private Long creationTime; 
            private String displayName; 
            private String name; 
            private String owner; 
            private String resources; 
            private String schema; 

            private Builder() {
            } 

            private Builder(Data model) {
                this._class = model._class;
                this.creationTime = model.creationTime;
                this.displayName = model.displayName;
                this.name = model.name;
                this.owner = model.owner;
                this.resources = model.resources;
                this.schema = model.schema;
            } 

            /**
             * <p>The class path that implements the function.</p>
             * 
             * <strong>example:</strong>
             * <p>com.example.udf.ExampleFunction</p>
             */
            public Builder _class(String _class) {
                this._class = _class;
                return this;
            }

            /**
             * <p>The creation time of the function. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1793520000000</p>
             */
            public Builder creationTime(Long creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The display name that consists of the project, schema, and function name.</p>
             * 
             * <strong>example:</strong>
             * <p>EXAMPLE_PROJECT.EXAMPLE_SCHEMA.example_function</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The function name.</p>
             * 
             * <strong>example:</strong>
             * <p>example_function</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The account identifier of the object owner.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The list of full names of resources referenced by the function, returned as strings.</p>
             * 
             * <strong>example:</strong>
             * <p>[example_project.example_schema.example.jar]</p>
             */
            public Builder resources(String resources) {
                this.resources = resources;
                return this;
            }

            /**
             * <p>The name of the target schema.</p>
             * 
             * <strong>example:</strong>
             * <p>example_schema</p>
             */
            public Builder schema(String schema) {
                this.schema = schema;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
