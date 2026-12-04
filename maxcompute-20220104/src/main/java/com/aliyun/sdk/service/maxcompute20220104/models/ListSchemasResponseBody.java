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
 * {@link ListSchemasResponseBody} extends {@link TeaModel}
 *
 * <p>ListSchemasResponseBody</p>
 */
public class ListSchemasResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListSchemasResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSchemasResponseBody create() {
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

        private Builder(ListSchemasResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of schemas on the current page and the pagination information.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListSchemasResponseBody build() {
            return new ListSchemasResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSchemasResponseBody} extends {@link TeaModel}
     *
     * <p>ListSchemasResponseBody</p>
     */
    public static class Schemas extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("creationTime")
        private Long creationTime;

        @com.aliyun.core.annotation.NameInMap("modifiedTime")
        private Long modifiedTime;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Schemas(Builder builder) {
            this.comment = builder.comment;
            this.creationTime = builder.creationTime;
            this.modifiedTime = builder.modifiedTime;
            this.name = builder.name;
            this.owner = builder.owner;
            this.projectName = builder.projectName;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Schemas create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return creationTime
         */
        public Long getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return modifiedTime
         */
        public Long getModifiedTime() {
            return this.modifiedTime;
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
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String comment; 
            private Long creationTime; 
            private Long modifiedTime; 
            private String name; 
            private String owner; 
            private String projectName; 
            private String type; 

            private Builder() {
            } 

            private Builder(Schemas model) {
                this.comment = model.comment;
                this.creationTime = model.creationTime;
                this.modifiedTime = model.modifiedTime;
                this.name = model.name;
                this.owner = model.owner;
                this.projectName = model.projectName;
                this.type = model.type;
            } 

            /**
             * <p>The comment of the schema.</p>
             * 
             * <strong>example:</strong>
             * <p>Schema containing sample data</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The creation time of the schema. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1793520000000</p>
             */
            public Builder creationTime(Long creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The last modification time of the schema. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1793520000000</p>
             */
            public Builder modifiedTime(Long modifiedTime) {
                this.modifiedTime = modifiedTime;
                return this;
            }

            /**
             * <p>The name of the schema.</p>
             * 
             * <strong>example:</strong>
             * <p>example_schema</p>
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
             * <p>The name of the target MaxCompute project.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The type of the schema.</p>
             * 
             * <strong>example:</strong>
             * <p>MANAGED</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Schemas build() {
                return new Schemas(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSchemasResponseBody} extends {@link TeaModel}
     *
     * <p>ListSchemasResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("marker")
        private String marker;

        @com.aliyun.core.annotation.NameInMap("maxItem")
        private Integer maxItem;

        @com.aliyun.core.annotation.NameInMap("schemas")
        private java.util.List<Schemas> schemas;

        private Data(Builder builder) {
            this.marker = builder.marker;
            this.maxItem = builder.maxItem;
            this.schemas = builder.schemas;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return marker
         */
        public String getMarker() {
            return this.marker;
        }

        /**
         * @return maxItem
         */
        public Integer getMaxItem() {
            return this.maxItem;
        }

        /**
         * @return schemas
         */
        public java.util.List<Schemas> getSchemas() {
            return this.schemas;
        }

        public static final class Builder {
            private String marker; 
            private Integer maxItem; 
            private java.util.List<Schemas> schemas; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.marker = model.marker;
                this.maxItem = model.maxItem;
                this.schemas = model.schemas;
            } 

            /**
             * <p>The pagination cursor for the next page. An empty value indicates that there are no more pages for the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>example_next_marker</p>
             */
            public Builder marker(String marker) {
                this.marker = marker;
                return this;
            }

            /**
             * <p>The number of entries returned on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder maxItem(Integer maxItem) {
                this.maxItem = maxItem;
                return this;
            }

            /**
             * <p>The list of schemas on the current page.</p>
             */
            public Builder schemas(java.util.List<Schemas> schemas) {
                this.schemas = schemas;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
