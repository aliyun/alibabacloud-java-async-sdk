// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.servicemesh20200111.models;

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
 * {@link DescribeClustersInServiceMeshResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeClustersInServiceMeshResponseBody</p>
 */
public class DescribeClustersInServiceMeshResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Clusters")
    private java.util.List<Clusters> clusters;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeClustersInServiceMeshResponseBody(Builder builder) {
        this.clusters = builder.clusters;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeClustersInServiceMeshResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusters
     */
    public java.util.List<Clusters> getClusters() {
        return this.clusters;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Clusters> clusters; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeClustersInServiceMeshResponseBody model) {
            this.clusters = model.clusters;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of clusters.</p>
         */
        public Builder clusters(java.util.List<Clusters> clusters) {
            this.clusters = clusters;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>31d3a0f0-07ed-4f6e-9004-1804498c****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeClustersInServiceMeshResponseBody build() {
            return new DescribeClustersInServiceMeshResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeClustersInServiceMeshResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClustersInServiceMeshResponseBody</p>
     */
    public static class AccessLogDashboards extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private AccessLogDashboards(Builder builder) {
            this.title = builder.title;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessLogDashboards create() {
            return builder().build();
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String title; 
            private String url; 

            private Builder() {
            } 

            private Builder(AccessLogDashboards model) {
                this.title = model.title;
                this.url = model.url;
            } 

            /**
             * <p>The title of the access log.</p>
             * 
             * <strong>example:</strong>
             * <p>mesh-access-log_details_cn</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The URL of the access log.</p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public AccessLogDashboards build() {
                return new AccessLogDashboards(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClustersInServiceMeshResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClustersInServiceMeshResponseBody</p>
     */
    public static class SMC extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        private SMC(Builder builder) {
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SMC create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(SMC model) {
                this.enabled = model.enabled;
            } 

            /**
             * <p>Indicates whether SMC-R optimization is enabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public SMC build() {
                return new SMC(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClustersInServiceMeshResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClustersInServiceMeshResponseBody</p>
     */
    public static class GuestClusterConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SMC")
        private SMC SMC;

        private GuestClusterConfig(Builder builder) {
            this.SMC = builder.SMC;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GuestClusterConfig create() {
            return builder().build();
        }

        /**
         * @return SMC
         */
        public SMC getSMC() {
            return this.SMC;
        }

        public static final class Builder {
            private SMC SMC; 

            private Builder() {
            } 

            private Builder(GuestClusterConfig model) {
                this.SMC = model.SMC;
            } 

            /**
             * <p>The SMC-R optimization configuration.</p>
             */
            public Builder SMC(SMC SMC) {
                this.SMC = SMC;
                return this;
            }

            public GuestClusterConfig build() {
                return new GuestClusterConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClustersInServiceMeshResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClustersInServiceMeshResponseBody</p>
     */
    public static class LoadBalancers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("EndpointType")
        private String endpointType;

        @com.aliyun.core.annotation.NameInMap("LoadBalancerId")
        private String loadBalancerId;

        private LoadBalancers(Builder builder) {
            this.endpoint = builder.endpoint;
            this.endpointType = builder.endpointType;
            this.loadBalancerId = builder.loadBalancerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LoadBalancers create() {
            return builder().build();
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return endpointType
         */
        public String getEndpointType() {
            return this.endpointType;
        }

        /**
         * @return loadBalancerId
         */
        public String getLoadBalancerId() {
            return this.loadBalancerId;
        }

        public static final class Builder {
            private String endpoint; 
            private String endpointType; 
            private String loadBalancerId; 

            private Builder() {
            } 

            private Builder(LoadBalancers model) {
                this.endpoint = model.endpoint;
                this.endpointType = model.endpointType;
                this.loadBalancerId = model.loadBalancerId;
            } 

            /**
             * <p>The address used to access the API server of the ACK cluster through load balancing.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://nlb-bp1example123456789.cn-hangzhou.nlb.aliyuncsslb.com:6443">https://nlb-bp1example123456789.cn-hangzhou.nlb.aliyuncsslb.com:6443</a></p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The endpoint type of the API server. private indicates the private network, and public indicates the public network.</p>
             * 
             * <strong>example:</strong>
             * <p>private</p>
             */
            public Builder endpointType(String endpointType) {
                this.endpointType = endpointType;
                return this;
            }

            /**
             * <p>The ID of the load balancing instance.</p>
             * 
             * <strong>example:</strong>
             * <p>nlb-bp1example123456789</p>
             */
            public Builder loadBalancerId(String loadBalancerId) {
                this.loadBalancerId = loadBalancerId;
                return this;
            }

            public LoadBalancers build() {
                return new LoadBalancers(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClustersInServiceMeshResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClustersInServiceMeshResponseBody</p>
     */
    public static class GuestClusterEndpoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CurrentServer")
        private String currentServer;

        @com.aliyun.core.annotation.NameInMap("LoadBalancers")
        private java.util.List<LoadBalancers> loadBalancers;

        @com.aliyun.core.annotation.NameInMap("LoadFailed")
        private Boolean loadFailed;

        private GuestClusterEndpoints(Builder builder) {
            this.currentServer = builder.currentServer;
            this.loadBalancers = builder.loadBalancers;
            this.loadFailed = builder.loadFailed;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GuestClusterEndpoints create() {
            return builder().build();
        }

        /**
         * @return currentServer
         */
        public String getCurrentServer() {
            return this.currentServer;
        }

        /**
         * @return loadBalancers
         */
        public java.util.List<LoadBalancers> getLoadBalancers() {
            return this.loadBalancers;
        }

        /**
         * @return loadFailed
         */
        public Boolean getLoadFailed() {
            return this.loadFailed;
        }

        public static final class Builder {
            private String currentServer; 
            private java.util.List<LoadBalancers> loadBalancers; 
            private Boolean loadFailed; 

            private Builder() {
            } 

            private Builder(GuestClusterEndpoints model) {
                this.currentServer = model.currentServer;
                this.loadBalancers = model.loadBalancers;
                this.loadFailed = model.loadFailed;
            } 

            /**
             * <p>The API server address of the ACK cluster currently used by ASM.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://192.0.2.10:6443">https://192.0.2.10:6443</a></p>
             */
            public Builder currentServer(String currentServer) {
                this.currentServer = currentServer;
                return this;
            }

            /**
             * <p>The list of load balancing instances attached to the API server of the ACK cluster.</p>
             */
            public Builder loadBalancers(java.util.List<LoadBalancers> loadBalancers) {
                this.loadBalancers = loadBalancers;
                return this;
            }

            /**
             * <p>Indicates whether the system failed to read the current API server address. true indicates that the read operation failed.</p>
             */
            public Builder loadFailed(Boolean loadFailed) {
                this.loadFailed = loadFailed;
                return this;
            }

            public GuestClusterEndpoints build() {
                return new GuestClusterEndpoints(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeClustersInServiceMeshResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeClustersInServiceMeshResponseBody</p>
     */
    public static class Clusters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessLogDashboards")
        private java.util.List<AccessLogDashboards> accessLogDashboards;

        @com.aliyun.core.annotation.NameInMap("ClusterDomain")
        private String clusterDomain;

        @com.aliyun.core.annotation.NameInMap("ClusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("ClusterType")
        private String clusterType;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("GuestClusterConfig")
        private GuestClusterConfig guestClusterConfig;

        @com.aliyun.core.annotation.NameInMap("GuestClusterEndpoints")
        private GuestClusterEndpoints guestClusterEndpoints;

        @com.aliyun.core.annotation.NameInMap("LogtailInstalledState")
        private String logtailInstalledState;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("SgId")
        private String sgId;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private Clusters(Builder builder) {
            this.accessLogDashboards = builder.accessLogDashboards;
            this.clusterDomain = builder.clusterDomain;
            this.clusterId = builder.clusterId;
            this.clusterType = builder.clusterType;
            this.creationTime = builder.creationTime;
            this.errorMessage = builder.errorMessage;
            this.guestClusterConfig = builder.guestClusterConfig;
            this.guestClusterEndpoints = builder.guestClusterEndpoints;
            this.logtailInstalledState = builder.logtailInstalledState;
            this.name = builder.name;
            this.regionId = builder.regionId;
            this.sgId = builder.sgId;
            this.state = builder.state;
            this.updateTime = builder.updateTime;
            this.version = builder.version;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Clusters create() {
            return builder().build();
        }

        /**
         * @return accessLogDashboards
         */
        public java.util.List<AccessLogDashboards> getAccessLogDashboards() {
            return this.accessLogDashboards;
        }

        /**
         * @return clusterDomain
         */
        public String getClusterDomain() {
            return this.clusterDomain;
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return clusterType
         */
        public String getClusterType() {
            return this.clusterType;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return guestClusterConfig
         */
        public GuestClusterConfig getGuestClusterConfig() {
            return this.guestClusterConfig;
        }

        /**
         * @return guestClusterEndpoints
         */
        public GuestClusterEndpoints getGuestClusterEndpoints() {
            return this.guestClusterEndpoints;
        }

        /**
         * @return logtailInstalledState
         */
        public String getLogtailInstalledState() {
            return this.logtailInstalledState;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return sgId
         */
        public String getSgId() {
            return this.sgId;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private java.util.List<AccessLogDashboards> accessLogDashboards; 
            private String clusterDomain; 
            private String clusterId; 
            private String clusterType; 
            private String creationTime; 
            private String errorMessage; 
            private GuestClusterConfig guestClusterConfig; 
            private GuestClusterEndpoints guestClusterEndpoints; 
            private String logtailInstalledState; 
            private String name; 
            private String regionId; 
            private String sgId; 
            private String state; 
            private String updateTime; 
            private String version; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(Clusters model) {
                this.accessLogDashboards = model.accessLogDashboards;
                this.clusterDomain = model.clusterDomain;
                this.clusterId = model.clusterId;
                this.clusterType = model.clusterType;
                this.creationTime = model.creationTime;
                this.errorMessage = model.errorMessage;
                this.guestClusterConfig = model.guestClusterConfig;
                this.guestClusterEndpoints = model.guestClusterEndpoints;
                this.logtailInstalledState = model.logtailInstalledState;
                this.name = model.name;
                this.regionId = model.regionId;
                this.sgId = model.sgId;
                this.state = model.state;
                this.updateTime = model.updateTime;
                this.version = model.version;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The list of access log configurations.</p>
             */
            public Builder accessLogDashboards(java.util.List<AccessLogDashboards> accessLogDashboards) {
                this.accessLogDashboards = accessLogDashboards;
                return this;
            }

            /**
             * <p>The domain name of the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>example.com</p>
             */
            public Builder clusterDomain(String clusterDomain) {
                this.clusterDomain = clusterDomain;
                return this;
            }

            /**
             * <p>The ID of the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>c80f45444b3da447da60a911390c2****</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The type of the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>Ask</p>
             */
            public Builder clusterType(String clusterType) {
                this.clusterType = clusterType;
                return this;
            }

            /**
             * <p>The time when the cluster was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-05-12T15:38:16+08:00</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>,</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The guest cluster configuration, including SMC-R optimization settings.</p>
             */
            public Builder guestClusterConfig(GuestClusterConfig guestClusterConfig) {
                this.guestClusterConfig = guestClusterConfig;
                return this;
            }

            /**
             * <p>The API server address of the ACK cluster currently used by ASM and the load balancing attach information for the cluster.</p>
             */
            public Builder guestClusterEndpoints(GuestClusterEndpoints guestClusterEndpoints) {
                this.guestClusterEndpoints = guestClusterEndpoints;
                return this;
            }

            /**
             * <p>The installation state of the Logtail component in the cluster. Valid values:</p>
             * <ul>
             * <li><p><code>logtail_installed</code>: The Logtail component is installed.</p>
             * </li>
             * <li><p><code>logtail_uninstalled</code>: The Logtail component is not installed.</p>
             * </li>
             * <li><p><code>logtail_state_get_error</code>: The installation of the Logtail component failed.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>logtail_installed</p>
             */
            public Builder logtailInstalledState(String logtailInstalledState) {
                this.logtailInstalledState = logtailInstalledState;
                return this;
            }

            /**
             * <p>The name of the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>ask1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the region where the cluster resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The ID of the security group.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp197668l6iupljy****</p>
             */
            public Builder sgId(String sgId) {
                this.sgId = sgId;
                return this;
            }

            /**
             * <p>The state of the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>running</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The time when the cluster was last updated.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-05-12T15:38:16+08:00</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The version of the cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>v1.16.6-aliyun.1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The ID of the VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-2zew0rajjkmxy2369****</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public Clusters build() {
                return new Clusters(this);
            } 

        } 

    }
}
