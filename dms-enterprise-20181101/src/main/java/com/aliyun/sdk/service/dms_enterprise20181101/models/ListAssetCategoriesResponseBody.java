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
 * {@link ListAssetCategoriesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAssetCategoriesResponseBody</p>
 */
public class ListAssetCategoriesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListAssetCategoriesResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAssetCategoriesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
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
        private java.util.List<Data> data; 
        private String errorCode; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListAssetCategoriesResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The folder tree (up to 4 levels).</p>
         */
        public Builder data(java.util.List<Data> data) {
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

        public ListAssetCategoriesResponseBody build() {
            return new ListAssetCategoriesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAssetCategoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAssetCategoriesResponseBody</p>
     */
    public static class Children extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Depth")
        private Integer depth;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        private Children(Builder builder) {
            this.depth = builder.depth;
            this.description = builder.description;
            this.id = builder.id;
            this.name = builder.name;
            this.path = builder.path;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Children create() {
            return builder().build();
        }

        /**
         * @return depth
         */
        public Integer getDepth() {
            return this.depth;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        public static final class Builder {
            private Integer depth; 
            private String description; 
            private Long id; 
            private String name; 
            private String path; 

            private Builder() {
            } 

            private Builder(Children model) {
                this.depth = model.depth;
                this.description = model.description;
                this.id = model.id;
                this.name = model.name;
                this.path = model.path;
            } 

            /**
             * <p>The level relative to the query starting point (starting from 1).</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder depth(Integer depth) {
                this.depth = depth;
                return this;
            }

            /**
             * <p>The folder description.</p>
             * 
             * <strong>example:</strong>
             * <p>tf-testacccn-hangzhou-name691-update</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The folder ID.</p>
             * 
             * <strong>example:</strong>
             * <p>526524</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The folder name.</p>
             * 
             * <strong>example:</strong>
             * <p>ai-popapi-test-idor-template</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The folder path from the query starting point.</p>
             * 
             * <strong>example:</strong>
             * <p>/</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            public Children build() {
                return new Children(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAssetCategoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAssetCategoriesResponseBody</p>
     */
    public static class ChildrenChildren extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Children")
        private java.util.List<Children> children;

        @com.aliyun.core.annotation.NameInMap("Depth")
        private Integer depth;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        private ChildrenChildren(Builder builder) {
            this.children = builder.children;
            this.depth = builder.depth;
            this.description = builder.description;
            this.id = builder.id;
            this.name = builder.name;
            this.path = builder.path;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChildrenChildren create() {
            return builder().build();
        }

        /**
         * @return children
         */
        public java.util.List<Children> getChildren() {
            return this.children;
        }

        /**
         * @return depth
         */
        public Integer getDepth() {
            return this.depth;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        public static final class Builder {
            private java.util.List<Children> children; 
            private Integer depth; 
            private String description; 
            private Long id; 
            private String name; 
            private String path; 

            private Builder() {
            } 

            private Builder(ChildrenChildren model) {
                this.children = model.children;
                this.depth = model.depth;
                this.description = model.description;
                this.id = model.id;
                this.name = model.name;
                this.path = model.path;
            } 

            /**
             * <p>The list of subfolders.</p>
             */
            public Builder children(java.util.List<Children> children) {
                this.children = children;
                return this;
            }

            /**
             * <p>The level relative to the query starting point (starting from 1).</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder depth(Integer depth) {
                this.depth = depth;
                return this;
            }

            /**
             * <p>The folder description.</p>
             * 
             * <strong>example:</strong>
             * <p>Downloading (round 1/2880)</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The folder ID.</p>
             * 
             * <strong>example:</strong>
             * <p>526523</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The folder name.</p>
             * 
             * <strong>example:</strong>
             * <p>Intelligent Decision Vehicle Control</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The folder path from the query starting point.</p>
             * 
             * <strong>example:</strong>
             * <p>${path}</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            public ChildrenChildren build() {
                return new ChildrenChildren(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAssetCategoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAssetCategoriesResponseBody</p>
     */
    public static class DataChildren extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Children")
        private java.util.List<ChildrenChildren> children;

        @com.aliyun.core.annotation.NameInMap("Depth")
        private Integer depth;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        private DataChildren(Builder builder) {
            this.children = builder.children;
            this.depth = builder.depth;
            this.description = builder.description;
            this.id = builder.id;
            this.name = builder.name;
            this.path = builder.path;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataChildren create() {
            return builder().build();
        }

        /**
         * @return children
         */
        public java.util.List<ChildrenChildren> getChildren() {
            return this.children;
        }

        /**
         * @return depth
         */
        public Integer getDepth() {
            return this.depth;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        public static final class Builder {
            private java.util.List<ChildrenChildren> children; 
            private Integer depth; 
            private String description; 
            private Long id; 
            private String name; 
            private String path; 

            private Builder() {
            } 

            private Builder(DataChildren model) {
                this.children = model.children;
                this.depth = model.depth;
                this.description = model.description;
                this.id = model.id;
                this.name = model.name;
                this.path = model.path;
            } 

            /**
             * <p>The list of subfolders.</p>
             */
            public Builder children(java.util.List<ChildrenChildren> children) {
                this.children = children;
                return this;
            }

            /**
             * <p>The level relative to the query starting point (starting from 1).</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder depth(Integer depth) {
                this.depth = depth;
                return this;
            }

            /**
             * <p>The folder description.</p>
             * 
             * <strong>example:</strong>
             * <p>tf-testacccn-hangzhou-name531</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The folder ID.</p>
             * 
             * <strong>example:</strong>
             * <p>526525</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The folder name.</p>
             * 
             * <strong>example:</strong>
             * <p>datasphere_dh_ods</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The folder path from the query starting point.</p>
             * 
             * <strong>example:</strong>
             * <p>bastionhost-cn-m7r1reel603</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            public DataChildren build() {
                return new DataChildren(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAssetCategoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAssetCategoriesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Children")
        private java.util.List<DataChildren> children;

        @com.aliyun.core.annotation.NameInMap("Depth")
        private Integer depth;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        private Data(Builder builder) {
            this.children = builder.children;
            this.depth = builder.depth;
            this.description = builder.description;
            this.id = builder.id;
            this.name = builder.name;
            this.path = builder.path;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return children
         */
        public java.util.List<DataChildren> getChildren() {
            return this.children;
        }

        /**
         * @return depth
         */
        public Integer getDepth() {
            return this.depth;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        public static final class Builder {
            private java.util.List<DataChildren> children; 
            private Integer depth; 
            private String description; 
            private Long id; 
            private String name; 
            private String path; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.children = model.children;
                this.depth = model.depth;
                this.description = model.description;
                this.id = model.id;
                this.name = model.name;
                this.path = model.path;
            } 

            /**
             * <p>The list of subfolders.</p>
             */
            public Builder children(java.util.List<DataChildren> children) {
                this.children = children;
                return this;
            }

            /**
             * <p>The level relative to the query starting point (starting from 1).</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder depth(Integer depth) {
                this.depth = depth;
                return this;
            }

            /**
             * <p>The folder description.</p>
             * 
             * <strong>example:</strong>
             * <p>Test</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The folder ID.</p>
             * 
             * <strong>example:</strong>
             * <p>526524</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The folder name.</p>
             * 
             * <strong>example:</strong>
             * <p>workspace-xxxx</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The folder path from the query starting point.</p>
             * 
             * <strong>example:</strong>
             * <p>/sandbox-prod/b/4/3081</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
