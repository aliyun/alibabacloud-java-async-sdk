// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListIntegrationPolicyResourcesResponseBody} extends {@link TeaModel}
 *
 * <p>ListIntegrationPolicyResourcesResponseBody</p>
 */
public class ListIntegrationPolicyResourcesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("resources")
    private java.util.List<Resources> resources;

    private ListIntegrationPolicyResourcesResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.resources = builder.resources;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIntegrationPolicyResourcesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resources
     */
    public java.util.List<Resources> getResources() {
        return this.resources;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<Resources> resources; 

        private Builder() {
        } 

        private Builder(ListIntegrationPolicyResourcesResponseBody model) {
            this.requestId = model.requestId;
            this.resources = model.resources;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>CD8BA7D6-995D-578D-9941-78B0FECD14B5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The resource information.</p>
         */
        public Builder resources(java.util.List<Resources> resources) {
            this.resources = resources;
            return this;
        }

        public ListIntegrationPolicyResourcesResponseBody build() {
            return new ListIntegrationPolicyResourcesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListIntegrationPolicyResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIntegrationPolicyResourcesResponseBody</p>
     */
    public static class Metadata extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("annotations")
        private java.util.Map<String, String> annotations;

        @com.aliyun.core.annotation.NameInMap("labels")
        private java.util.Map<String, String> labels;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("namespace")
        private String namespace;

        private Metadata(Builder builder) {
            this.annotations = builder.annotations;
            this.labels = builder.labels;
            this.name = builder.name;
            this.namespace = builder.namespace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Metadata create() {
            return builder().build();
        }

        /**
         * @return annotations
         */
        public java.util.Map<String, String> getAnnotations() {
            return this.annotations;
        }

        /**
         * @return labels
         */
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        public static final class Builder {
            private java.util.Map<String, String> annotations; 
            private java.util.Map<String, String> labels; 
            private String name; 
            private String namespace; 

            private Builder() {
            } 

            private Builder(Metadata model) {
                this.annotations = model.annotations;
                this.labels = model.labels;
                this.name = model.name;
                this.namespace = model.namespace;
            } 

            /**
             * <p>The annotations.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;prometheus.io/path&quot;:&quot;/metrics&quot;}</p>
             */
            public Builder annotations(java.util.Map<String, String> annotations) {
                this.annotations = annotations;
                return this;
            }

            /**
             * <p>The labels of the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;app&quot;:&quot;cms-exporter&quot;}</p>
             */
            public Builder labels(java.util.Map<String, String> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The name of the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>mysql-exporter</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The namespace of the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>arms-prom</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            public Metadata build() {
                return new Metadata(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIntegrationPolicyResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIntegrationPolicyResourcesResponseBody</p>
     */
    public static class Resources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("apiVersion")
        private String apiVersion;

        @com.aliyun.core.annotation.NameInMap("kind")
        private String kind;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private Metadata metadata;

        @com.aliyun.core.annotation.NameInMap("spec")
        private Object spec;

        @com.aliyun.core.annotation.NameInMap("status")
        private Object status;

        private Resources(Builder builder) {
            this.apiVersion = builder.apiVersion;
            this.kind = builder.kind;
            this.metadata = builder.metadata;
            this.spec = builder.spec;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resources create() {
            return builder().build();
        }

        /**
         * @return apiVersion
         */
        public String getApiVersion() {
            return this.apiVersion;
        }

        /**
         * @return kind
         */
        public String getKind() {
            return this.kind;
        }

        /**
         * @return metadata
         */
        public Metadata getMetadata() {
            return this.metadata;
        }

        /**
         * @return spec
         */
        public Object getSpec() {
            return this.spec;
        }

        /**
         * @return status
         */
        public Object getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String apiVersion; 
            private String kind; 
            private Metadata metadata; 
            private Object spec; 
            private Object status; 

            private Builder() {
            } 

            private Builder(Resources model) {
                this.apiVersion = model.apiVersion;
                this.kind = model.kind;
                this.metadata = model.metadata;
                this.spec = model.spec;
                this.status = model.status;
            } 

            /**
             * <p>The API version.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder apiVersion(String apiVersion) {
                this.apiVersion = apiVersion;
                return this;
            }

            /**
             * <p>The name of the current resource. This field is read-only.</p>
             * 
             * <strong>example:</strong>
             * <p>Pod</p>
             */
            public Builder kind(String kind) {
                this.kind = kind;
                return this;
            }

            /**
             * <p>The resource metadata.</p>
             */
            public Builder metadata(Metadata metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>The resource specification.</p>
             * 
             * <strong>example:</strong>
             * <p>xxxx</p>
             */
            public Builder spec(Object spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The resource status.</p>
             * 
             * <strong>example:</strong>
             * <p>xxx</p>
             */
            public Builder status(Object status) {
                this.status = status;
                return this;
            }

            public Resources build() {
                return new Resources(this);
            } 

        } 

    }
}
