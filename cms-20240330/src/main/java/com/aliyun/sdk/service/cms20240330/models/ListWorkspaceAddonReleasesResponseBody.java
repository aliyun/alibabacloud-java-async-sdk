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
 * {@link ListWorkspaceAddonReleasesResponseBody} extends {@link TeaModel}
 *
 * <p>ListWorkspaceAddonReleasesResponseBody</p>
 */
public class ListWorkspaceAddonReleasesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("releases")
    private java.util.List<Releases> releases;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListWorkspaceAddonReleasesResponseBody(Builder builder) {
        this.nextToken = builder.nextToken;
        this.releases = builder.releases;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListWorkspaceAddonReleasesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return releases
     */
    public java.util.List<Releases> getReleases() {
        return this.releases;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String nextToken; 
        private java.util.List<Releases> releases; 
        private String requestId; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListWorkspaceAddonReleasesResponseBody model) {
            this.nextToken = model.nextToken;
            this.releases = model.releases;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>The pagination token for the next page. An empty value indicates that no more pages are available. The example shows only the format. Do not construct the value.</p>
         * 
         * <strong>example:</strong>
         * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDowLjE2NS4w</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The add-on releases on the current page. To query the next page, use the nextToken value in the response.</p>
         */
        public Builder releases(java.util.List<Releases> releases) {
            this.releases = releases;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used to locate server-side requests and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of releases that meet the query conditions, including those on subsequent pages that have not been returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListWorkspaceAddonReleasesResponseBody build() {
            return new ListWorkspaceAddonReleasesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListWorkspaceAddonReleasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspaceAddonReleasesResponseBody</p>
     */
    public static class EntityQueries extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("entityType")
        private String entityType;

        @com.aliyun.core.annotation.NameInMap("spl")
        private String spl;

        private EntityQueries(Builder builder) {
            this.entityType = builder.entityType;
            this.spl = builder.spl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EntityQueries create() {
            return builder().build();
        }

        /**
         * @return entityType
         */
        public String getEntityType() {
            return this.entityType;
        }

        /**
         * @return spl
         */
        public String getSpl() {
            return this.spl;
        }

        public static final class Builder {
            private String entityType; 
            private String spl; 

            private Builder() {
            } 

            private Builder(EntityQueries model) {
                this.entityType = model.entityType;
                this.spl = model.spl;
            } 

            /**
             * <p>The cloud service entity type corresponding to this query, which is the same as the entity type bound to the add-on in the current environment.</p>
             * 
             * <strong>example:</strong>
             * <p>acs.ecs.instance</p>
             */
            public Builder entityType(String entityType) {
                this.entityType = entityType;
                return this;
            }

            /**
             * <p>The Search Processing Language (SPL) query for this entity type. Filter conditions are retained in this statement.</p>
             * 
             * <strong>example:</strong>
             * <p>.entity with(type=&quot;acs.ecs.instance&quot;)</p>
             */
            public Builder spl(String spl) {
                this.spl = spl;
                return this;
            }

            public EntityQueries build() {
                return new EntityQueries(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWorkspaceAddonReleasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspaceAddonReleasesResponseBody</p>
     */
    public static class Metadata extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("namespace")
        private String namespace;

        private Metadata(Builder builder) {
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
            private String name; 
            private String namespace; 

            private Builder() {
            } 

            private Builder(Metadata model) {
                this.name = model.name;
                this.namespace = model.namespace;
            } 

            /**
             * <p>The name of the storage resource.</p>
             * 
             * <strong>example:</strong>
             * <p>storage-prometheus</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The namespace of the storage resource.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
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
     * {@link ListWorkspaceAddonReleasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspaceAddonReleasesResponseBody</p>
     */
    public static class Spec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("entityId")
        private String entityId;

        @com.aliyun.core.annotation.NameInMap("instance")
        private String instance;

        @com.aliyun.core.annotation.NameInMap("instanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("shareScope")
        private String shareScope;

        @com.aliyun.core.annotation.NameInMap("storageType")
        private String storageType;

        @com.aliyun.core.annotation.NameInMap("userId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Spec(Builder builder) {
            this.entityId = builder.entityId;
            this.instance = builder.instance;
            this.instanceName = builder.instanceName;
            this.project = builder.project;
            this.region = builder.region;
            this.shareScope = builder.shareScope;
            this.storageType = builder.storageType;
            this.userId = builder.userId;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Spec create() {
            return builder().build();
        }

        /**
         * @return entityId
         */
        public String getEntityId() {
            return this.entityId;
        }

        /**
         * @return instance
         */
        public String getInstance() {
            return this.instance;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return shareScope
         */
        public String getShareScope() {
            return this.shareScope;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String entityId; 
            private String instance; 
            private String instanceName; 
            private String project; 
            private String region; 
            private String shareScope; 
            private String storageType; 
            private String userId; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Spec model) {
                this.entityId = model.entityId;
                this.instance = model.instance;
                this.instanceName = model.instanceName;
                this.project = model.project;
                this.region = model.region;
                this.shareScope = model.shareScope;
                this.storageType = model.storageType;
                this.userId = model.userId;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The entity ID when narrowed down to a single entity. This field is empty if no entity is specified.</p>
             * 
             * <strong>example:</strong>
             * <p>i-bp1example</p>
             */
            public Builder entityId(String entityId) {
                this.entityId = entityId;
                return this;
            }

            /**
             * <p>The specified storage instance. For the Prometheus type, this is the Prometheus instance ID. For the log type, this is the LogStore name.</p>
             * 
             * <strong>example:</strong>
             * <p>prom-0123456789abcdef</p>
             */
            public Builder instance(String instance) {
                this.instance = instance;
                return this;
            }

            /**
             * <p>The display name of the storage instance.</p>
             * 
             * <strong>example:</strong>
             * <p>workspace-prometheus</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The project to which the logs or metrics belong.</p>
             * 
             * <strong>example:</strong>
             * <p>cms-project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The region where the storage instance resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The sharing scope of the storage. Valid values: Environment, Region, Workspace, and Custom. Policy and Environment are both shared at the environment level.</p>
             * 
             * <strong>example:</strong>
             * <p>Workspace</p>
             */
            public Builder shareScope(String shareScope) {
                this.shareScope = shareScope;
                return this;
            }

            /**
             * <p>The storage type. Common values include Prometheus, LogStore, TraceStore, EventStore, EntityStore, ApmStore, and PrometheusCluster.</p>
             * 
             * <strong>example:</strong>
             * <p>Prometheus</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            /**
             * <p>The ID of the Alibaba Cloud account to which the storage belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The name of the workspace to which the storage belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Spec build() {
                return new Spec(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWorkspaceAddonReleasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspaceAddonReleasesResponseBody</p>
     */
    public static class Status extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("interURL")
        private String interURL;

        @com.aliyun.core.annotation.NameInMap("intraURL")
        private String intraURL;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("promMetricStore")
        private String promMetricStore;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("storageType")
        private String storageType;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Status(Builder builder) {
            this.instanceId = builder.instanceId;
            this.interURL = builder.interURL;
            this.intraURL = builder.intraURL;
            this.name = builder.name;
            this.project = builder.project;
            this.promMetricStore = builder.promMetricStore;
            this.region = builder.region;
            this.storageType = builder.storageType;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Status create() {
            return builder().build();
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return interURL
         */
        public String getInterURL() {
            return this.interURL;
        }

        /**
         * @return intraURL
         */
        public String getIntraURL() {
            return this.intraURL;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return promMetricStore
         */
        public String getPromMetricStore() {
            return this.promMetricStore;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String instanceId; 
            private String interURL; 
            private String intraURL; 
            private String name; 
            private String project; 
            private String promMetricStore; 
            private String region; 
            private String storageType; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Status model) {
                this.instanceId = model.instanceId;
                this.interURL = model.interURL;
                this.intraURL = model.intraURL;
                this.name = model.name;
                this.project = model.project;
                this.promMetricStore = model.promMetricStore;
                this.region = model.region;
                this.storageType = model.storageType;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The actual storage instance ID. For the Prometheus type, this is the Prometheus instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>prom-0123456789abcdef</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The public network access endpoint of the storage instance.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cn-hangzhou.arms.aliyuncs.com">https://cn-hangzhou.arms.aliyuncs.com</a></p>
             */
            public Builder interURL(String interURL) {
                this.interURL = interURL;
                return this;
            }

            /**
             * <p>The internal network access endpoint of the storage instance.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cn-hangzhou-intranet.arms.aliyuncs.com">https://cn-hangzhou-intranet.arms.aliyuncs.com</a></p>
             */
            public Builder intraURL(String intraURL) {
                this.intraURL = intraURL;
                return this;
            }

            /**
             * <p>The name of the storage status record.</p>
             * 
             * <strong>example:</strong>
             * <p>storage-prometheus</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The actual project to which data is written.</p>
             * 
             * <strong>example:</strong>
             * <p>cms-project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The name of the Prometheus metric store. This field is empty for non-Prometheus storage.</p>
             * 
             * <strong>example:</strong>
             * <p>metricstore-example</p>
             */
            public Builder promMetricStore(String promMetricStore) {
                this.promMetricStore = promMetricStore;
                return this;
            }

            /**
             * <p>The region where the actual storage instance resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The actual storage type, which uses the same set of values as spec.storageType.</p>
             * 
             * <strong>example:</strong>
             * <p>Prometheus</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            /**
             * <p>The name of the workspace to which the actual storage belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Status build() {
                return new Status(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWorkspaceAddonReleasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspaceAddonReleasesResponseBody</p>
     */
    public static class Storages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("apiVersion")
        private String apiVersion;

        @com.aliyun.core.annotation.NameInMap("kind")
        private String kind;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private Metadata metadata;

        @com.aliyun.core.annotation.NameInMap("spec")
        private Spec spec;

        @com.aliyun.core.annotation.NameInMap("status")
        private Status status;

        private Storages(Builder builder) {
            this.apiVersion = builder.apiVersion;
            this.kind = builder.kind;
            this.metadata = builder.metadata;
            this.spec = builder.spec;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Storages create() {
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
        public Spec getSpec() {
            return this.spec;
        }

        /**
         * @return status
         */
        public Status getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String apiVersion; 
            private String kind; 
            private Metadata metadata; 
            private Spec spec; 
            private Status status; 

            private Builder() {
            } 

            private Builder(Storages model) {
                this.apiVersion = model.apiVersion;
                this.kind = model.kind;
                this.metadata = model.metadata;
                this.spec = model.spec;
                this.status = model.status;
            } 

            /**
             * <p>The API version of the storage resource.</p>
             * 
             * <strong>example:</strong>
             * <p>o11y.aliyun.dev/v1alpha1</p>
             */
            public Builder apiVersion(String apiVersion) {
                this.apiVersion = apiVersion;
                return this;
            }

            /**
             * <p>The kind of the storage resource. The value is fixed as StorageRequirement.</p>
             * 
             * <strong>example:</strong>
             * <p>StorageRequirement</p>
             */
            public Builder kind(String kind) {
                this.kind = kind;
                return this;
            }

            /**
             * <p>The name and namespace of the storage resource.</p>
             */
            public Builder metadata(Metadata metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>The expected storage type, sharing scope, region, and instance.</p>
             */
            public Builder spec(Spec spec) {
                this.spec = spec;
                return this;
            }

            /**
             * <p>The actual status of the storage instance, including the instance ID, project, and access endpoints.</p>
             */
            public Builder status(Status status) {
                this.status = status;
                return this;
            }

            public Storages build() {
                return new Storages(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWorkspaceAddonReleasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspaceAddonReleasesResponseBody</p>
     */
    public static class Releases extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("addonName")
        private String addonName;

        @com.aliyun.core.annotation.NameInMap("entityGroupId")
        private String entityGroupId;

        @com.aliyun.core.annotation.NameInMap("entityQueries")
        private java.util.List<EntityQueries> entityQueries;

        @com.aliyun.core.annotation.NameInMap("envType")
        private String envType;

        @com.aliyun.core.annotation.NameInMap("policyId")
        private String policyId;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("releaseId")
        private String releaseId;

        @com.aliyun.core.annotation.NameInMap("releaseName")
        private String releaseName;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("storages")
        private java.util.List<Storages> storages;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Releases(Builder builder) {
            this.addonName = builder.addonName;
            this.entityGroupId = builder.entityGroupId;
            this.entityQueries = builder.entityQueries;
            this.envType = builder.envType;
            this.policyId = builder.policyId;
            this.regionId = builder.regionId;
            this.releaseId = builder.releaseId;
            this.releaseName = builder.releaseName;
            this.status = builder.status;
            this.storages = builder.storages;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Releases create() {
            return builder().build();
        }

        /**
         * @return addonName
         */
        public String getAddonName() {
            return this.addonName;
        }

        /**
         * @return entityGroupId
         */
        public String getEntityGroupId() {
            return this.entityGroupId;
        }

        /**
         * @return entityQueries
         */
        public java.util.List<EntityQueries> getEntityQueries() {
            return this.entityQueries;
        }

        /**
         * @return envType
         */
        public String getEnvType() {
            return this.envType;
        }

        /**
         * @return policyId
         */
        public String getPolicyId() {
            return this.policyId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return releaseId
         */
        public String getReleaseId() {
            return this.releaseId;
        }

        /**
         * @return releaseName
         */
        public String getReleaseName() {
            return this.releaseName;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return storages
         */
        public java.util.List<Storages> getStorages() {
            return this.storages;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String addonName; 
            private String entityGroupId; 
            private java.util.List<EntityQueries> entityQueries; 
            private String envType; 
            private String policyId; 
            private String regionId; 
            private String releaseId; 
            private String releaseName; 
            private String status; 
            private java.util.List<Storages> storages; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Releases model) {
                this.addonName = model.addonName;
                this.entityGroupId = model.entityGroupId;
                this.entityQueries = model.entityQueries;
                this.envType = model.envType;
                this.policyId = model.policyId;
                this.regionId = model.regionId;
                this.releaseId = model.releaseId;
                this.releaseName = model.releaseName;
                this.status = model.status;
                this.storages = model.storages;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The name of the add-on installed by this release.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud-acs-ecs-monitor</p>
             */
            public Builder addonName(String addonName) {
                this.addonName = addonName;
                return this;
            }

            /**
             * <p>The ID of the entity group used by this release to deliver data. The primary release and sub-releases installed in the same batch share this entity group.</p>
             * 
             * <strong>example:</strong>
             * <p>eg-c61103c012345678</p>
             */
            public Builder entityGroupId(String entityGroupId) {
                this.entityGroupId = entityGroupId;
                return this;
            }

            /**
             * <p>The statements used to query the workspace EntityStore and retrieve connected entities. Only queries that match the entity type bound to the add-on in the current environment are retained. This field is empty if no type is bound or the group does not contain this type.</p>
             */
            public Builder entityQueries(java.util.List<EntityQueries> entityQueries) {
                this.entityQueries = entityQueries;
                return this;
            }

            /**
             * <p>The environment type to which this release belongs, which is the same as the envType in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>Cloud</p>
             */
            public Builder envType(String envType) {
                this.envType = envType;
                return this;
            }

            /**
             * <p>The ID of the integration policy used to install this release.</p>
             * 
             * <strong>example:</strong>
             * <p>env-0123456789abcdef</p>
             */
            public Builder policyId(String policyId) {
                this.policyId = policyId;
                return this;
            }

            /**
             * <p>The region where the release resides, which is the same as the endpoint region of this request.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The unique identifier of the add-on release.</p>
             * 
             * <strong>example:</strong>
             * <p>a1b2c3d4-e5f6-7890-abcd-ef1234567890</p>
             */
            public Builder releaseId(String releaseId) {
                this.releaseId = releaseId;
                return this;
            }

            /**
             * <p>The name of the add-on release.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud-acs-ecs-monitor</p>
             */
            public Builder releaseName(String releaseName) {
                this.releaseName = releaseName;
                return this;
            }

            /**
             * <p>The installation result. Ready indicates that the release is ready. NotReady indicates that the release is not ready.</p>
             * 
             * <strong>example:</strong>
             * <p>Ready</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The storage instances associated with this release.</p>
             */
            public Builder storages(java.util.List<Storages> storages) {
                this.storages = storages;
                return this;
            }

            /**
             * <p>The name of the workspace to which this release belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Releases build() {
                return new Releases(this);
            } 

        } 

    }
}
