// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link ForceDeleteSourceResponseBody} extends {@link TeaModel}
 *
 * <p>ForceDeleteSourceResponseBody</p>
 */
public class ForceDeleteSourceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ForceDeleteSourceResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ForceDeleteSourceResponseBody create() {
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

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ForceDeleteSourceResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The business status code. Ok is returned when the request is successful. When the preview is successful, you must also check data.blocker.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The impact preview for a force delete. This field is empty when the confirmation is successful.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message returned when the request fails. This field can be omitted when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>preview the current impact and confirm it before force deleting the ACK source.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A28C95D0-073A-4E5E-A601-82283F4DB922</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ForceDeleteSourceResponseBody build() {
            return new ForceDeleteSourceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ForceDeleteSourceResponseBody} extends {@link TeaModel}
     *
     * <p>ForceDeleteSourceResponseBody</p>
     */
    public static class RemainingSources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("clusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("sourceId")
        private String sourceId;

        private RemainingSources(Builder builder) {
            this.clusterId = builder.clusterId;
            this.name = builder.name;
            this.sourceId = builder.sourceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RemainingSources create() {
            return builder().build();
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceId
         */
        public String getSourceId() {
            return this.sourceId;
        }

        public static final class Builder {
            private String clusterId; 
            private String name; 
            private String sourceId; 

            private Builder() {
            } 

            private Builder(RemainingSources model) {
                this.clusterId = model.clusterId;
                this.name = model.name;
                this.sourceId = model.sourceId;
            } 

            /**
             * <p>The ID of the ACK cluster to which the target service source belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>c00000000000000000000000000000001</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The name of the target ACK service source in the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>ack-source-a</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the target ACK service source.</p>
             * 
             * <strong>example:</strong>
             * <p>src-dc000000000000000001</p>
             */
            public Builder sourceId(String sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            public RemainingSources build() {
                return new RemainingSources(this);
            } 

        } 

    }
    /**
     * 
     * {@link ForceDeleteSourceResponseBody} extends {@link TeaModel}
     *
     * <p>ForceDeleteSourceResponseBody</p>
     */
    public static class Routes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("deployStatus")
        private String deployStatus;

        @com.aliyun.core.annotation.NameInMap("environmentId")
        private String environmentId;

        @com.aliyun.core.annotation.NameInMap("httpApiId")
        private String httpApiId;

        @com.aliyun.core.annotation.NameInMap("kind")
        private String kind;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("routeId")
        private String routeId;

        @com.aliyun.core.annotation.NameInMap("serviceIds")
        private java.util.List<String> serviceIds;

        private Routes(Builder builder) {
            this.deployStatus = builder.deployStatus;
            this.environmentId = builder.environmentId;
            this.httpApiId = builder.httpApiId;
            this.kind = builder.kind;
            this.name = builder.name;
            this.routeId = builder.routeId;
            this.serviceIds = builder.serviceIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Routes create() {
            return builder().build();
        }

        /**
         * @return deployStatus
         */
        public String getDeployStatus() {
            return this.deployStatus;
        }

        /**
         * @return environmentId
         */
        public String getEnvironmentId() {
            return this.environmentId;
        }

        /**
         * @return httpApiId
         */
        public String getHttpApiId() {
            return this.httpApiId;
        }

        /**
         * @return kind
         */
        public String getKind() {
            return this.kind;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return routeId
         */
        public String getRouteId() {
            return this.routeId;
        }

        /**
         * @return serviceIds
         */
        public java.util.List<String> getServiceIds() {
            return this.serviceIds;
        }

        public static final class Builder {
            private String deployStatus; 
            private String environmentId; 
            private String httpApiId; 
            private String kind; 
            private String name; 
            private String routeId; 
            private java.util.List<String> serviceIds; 

            private Builder() {
            } 

            private Builder(Routes model) {
                this.deployStatus = model.deployStatus;
                this.environmentId = model.environmentId;
                this.httpApiId = model.httpApiId;
                this.kind = model.kind;
                this.name = model.name;
                this.routeId = model.routeId;
                this.serviceIds = model.serviceIds;
            } 

            /**
             * <p>The deployment status. Valid values: NotDeployed, Deploying, Deployed, and DeployFailed.</p>
             * 
             * <strong>example:</strong>
             * <p>Deployed</p>
             */
            public Builder deployStatus(String deployStatus) {
                this.deployStatus = deployStatus;
                return this;
            }

            /**
             * <p>The ID of the environment where the route resides. This field is not returned when kind is GatewayRoute.</p>
             * 
             * <strong>example:</strong>
             * <p>env-xxx</p>
             */
            public Builder environmentId(String environmentId) {
                this.environmentId = environmentId;
                return this;
            }

            /**
             * <p>The ID of the HTTP API to which the route belongs. This field is not returned when kind is GatewayRoute.</p>
             * 
             * <strong>example:</strong>
             * <p>api-xxx</p>
             */
            public Builder httpApiId(String httpApiId) {
                this.httpApiId = httpApiId;
                return this;
            }

            /**
             * <p>The route type. Valid values: GatewayRoute, HttpApiRoute, HttpApiOperation, and HttpApiEnvironment.</p>
             * 
             * <strong>example:</strong>
             * <p>GatewayRoute</p>
             */
            public Builder kind(String kind) {
                this.kind = kind;
                return this;
            }

            /**
             * <p>The name of the affected route.</p>
             * 
             * <strong>example:</strong>
             * <p>httpbin</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the affected route or HTTP API published route. The specific type is indicated by the kind field.</p>
             * 
             * <strong>example:</strong>
             * <p>gr-dc000000000000000001</p>
             */
            public Builder routeId(String routeId) {
                this.routeId = routeId;
                return this;
            }

            /**
             * <p>The list of IDs of the affected services referenced by the route.</p>
             */
            public Builder serviceIds(java.util.List<String> serviceIds) {
                this.serviceIds = serviceIds;
                return this;
            }

            public Routes build() {
                return new Routes(this);
            } 

        } 

    }
    /**
     * 
     * {@link ForceDeleteSourceResponseBody} extends {@link TeaModel}
     *
     * <p>ForceDeleteSourceResponseBody</p>
     */
    public static class Ports extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        private Ports(Builder builder) {
            this.name = builder.name;
            this.port = builder.port;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ports create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String name; 
            private Integer port; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(Ports model) {
                this.name = model.name;
                this.port = model.port;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The name of the service port, such as http.</p>
             * 
             * <strong>example:</strong>
             * <p>http</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The port number listened to by the service.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The service protocol. Valid values: HTTP, HTTPS, TCP, UDP, GRPC, and DUBBO.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public Ports build() {
                return new Ports(this);
            } 

        } 

    }
    /**
     * 
     * {@link ForceDeleteSourceResponseBody} extends {@link TeaModel}
     *
     * <p>ForceDeleteSourceResponseBody</p>
     */
    public static class Services extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("ports")
        private java.util.List<Ports> ports;

        @com.aliyun.core.annotation.NameInMap("referencesSource")
        private Boolean referencesSource;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        private Services(Builder builder) {
            this.name = builder.name;
            this.namespace = builder.namespace;
            this.ports = builder.ports;
            this.referencesSource = builder.referencesSource;
            this.serviceId = builder.serviceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Services create() {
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

        /**
         * @return ports
         */
        public java.util.List<Ports> getPorts() {
            return this.ports;
        }

        /**
         * @return referencesSource
         */
        public Boolean getReferencesSource() {
            return this.referencesSource;
        }

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        public static final class Builder {
            private String name; 
            private String namespace; 
            private java.util.List<Ports> ports; 
            private Boolean referencesSource; 
            private String serviceId; 

            private Builder() {
            } 

            private Builder(Services model) {
                this.name = model.name;
                this.namespace = model.namespace;
                this.ports = model.ports;
                this.referencesSource = model.referencesSource;
                this.serviceId = model.serviceId;
            } 

            /**
             * <p>The name of the Kubernetes service.</p>
             * 
             * <strong>example:</strong>
             * <p>httpbin</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The namespace of the Kubernetes service.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>The list of ports listened to by the service.</p>
             */
            public Builder ports(java.util.List<Ports> ports) {
                this.ports = ports;
                return this;
            }

            /**
             * <p>Indicates whether a reference to the target source is recorded. A value of false indicates that the service may be affected.</p>
             */
            public Builder referencesSource(Boolean referencesSource) {
                this.referencesSource = referencesSource;
                return this;
            }

            /**
             * <p>The ID of the gateway service, which corresponds to the affected service to be verified.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-dc000000000000000001</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            public Services build() {
                return new Services(this);
            } 

        } 

    }
    /**
     * 
     * {@link ForceDeleteSourceResponseBody} extends {@link TeaModel}
     *
     * <p>ForceDeleteSourceResponseBody</p>
     */
    public static class Source extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("clusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("sourceId")
        private String sourceId;

        private Source(Builder builder) {
            this.clusterId = builder.clusterId;
            this.name = builder.name;
            this.sourceId = builder.sourceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Source create() {
            return builder().build();
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceId
         */
        public String getSourceId() {
            return this.sourceId;
        }

        public static final class Builder {
            private String clusterId; 
            private String name; 
            private String sourceId; 

            private Builder() {
            } 

            private Builder(Source model) {
                this.clusterId = model.clusterId;
                this.name = model.name;
                this.sourceId = model.sourceId;
            } 

            /**
             * <p>The ID of the ACK cluster to which the target service source belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>c00000000000000000000000000000001</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The name of the target ACK service source in the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>ack-source-a</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the target ACK service source.</p>
             * 
             * <strong>example:</strong>
             * <p>src-dc000000000000000001</p>
             */
            public Builder sourceId(String sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            public Source build() {
                return new Source(this);
            } 

        } 

    }
    /**
     * 
     * {@link ForceDeleteSourceResponseBody} extends {@link TeaModel}
     *
     * <p>ForceDeleteSourceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("blocker")
        private String blocker;

        @com.aliyun.core.annotation.NameInMap("confirmationToken")
        private String confirmationToken;

        @com.aliyun.core.annotation.NameInMap("remainingSources")
        private java.util.List<RemainingSources> remainingSources;

        @com.aliyun.core.annotation.NameInMap("routes")
        private java.util.List<Routes> routes;

        @com.aliyun.core.annotation.NameInMap("services")
        private java.util.List<Services> services;

        @com.aliyun.core.annotation.NameInMap("source")
        private Source source;

        @com.aliyun.core.annotation.NameInMap("warning")
        private String warning;

        private Data(Builder builder) {
            this.blocker = builder.blocker;
            this.confirmationToken = builder.confirmationToken;
            this.remainingSources = builder.remainingSources;
            this.routes = builder.routes;
            this.services = builder.services;
            this.source = builder.source;
            this.warning = builder.warning;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return blocker
         */
        public String getBlocker() {
            return this.blocker;
        }

        /**
         * @return confirmationToken
         */
        public String getConfirmationToken() {
            return this.confirmationToken;
        }

        /**
         * @return remainingSources
         */
        public java.util.List<RemainingSources> getRemainingSources() {
            return this.remainingSources;
        }

        /**
         * @return routes
         */
        public java.util.List<Routes> getRoutes() {
            return this.routes;
        }

        /**
         * @return services
         */
        public java.util.List<Services> getServices() {
            return this.services;
        }

        /**
         * @return source
         */
        public Source getSource() {
            return this.source;
        }

        /**
         * @return warning
         */
        public String getWarning() {
            return this.warning;
        }

        public static final class Builder {
            private String blocker; 
            private String confirmationToken; 
            private java.util.List<RemainingSources> remainingSources; 
            private java.util.List<Routes> routes; 
            private java.util.List<Services> services; 
            private Source source; 
            private String warning; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.blocker = model.blocker;
                this.confirmationToken = model.confirmationToken;
                this.remainingSources = model.remainingSources;
                this.routes = model.routes;
                this.services = model.services;
                this.source = model.source;
                this.warning = model.warning;
            } 

            /**
             * <p>The business reason that prevents a force delete. The confirmation token is not returned when a blocker exists.</p>
             * 
             * <strong>example:</strong>
             * <p>LastMountedACKSource</p>
             */
            public Builder blocker(String blocker) {
                this.blocker = blocker;
                return this;
            }

            /**
             * <p>The short-lived confirmation token for the user, source, and impact list.</p>
             * 
             * <strong>example:</strong>
             * <p>Zm9yY2UgZGVsZXRlIGRvY3VtZW50YXRpb24gdG9rZW4</p>
             */
            public Builder confirmationToken(String confirmationToken) {
                this.confirmationToken = confirmationToken;
                return this;
            }

            /**
             * <p>Other mounted ACK sources on the same gateway. A maximum of one item is returned for each cluster. You must verify whether these clusters can provide services with the same name, namespace, and port, and whether the backend instances are available.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;sourceId&quot;:&quot;src-dc000000000000000002&quot;,&quot;name&quot;:&quot;ack-source-b&quot;,&quot;clusterId&quot;:&quot;c00000000000000000000000000000002&quot;}]</p>
             */
            public Builder remainingSources(java.util.List<RemainingSources> remainingSources) {
                this.remainingSources = remainingSources;
                return this;
            }

            /**
             * <p>The routes or HTTP API publishing environments that reference the affected services, including saved or published backend references. The serviceIds field lists the IDs of the associated affected services.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;routeId&quot;:&quot;gr-dc000000000000000001&quot;,&quot;name&quot;:&quot;httpbin&quot;,&quot;kind&quot;:&quot;GatewayRoute&quot;,&quot;serviceIds&quot;:[&quot;svc-dc000000000000000001&quot;]}]</p>
             */
            public Builder routes(java.util.List<Routes> routes) {
                this.routes = routes;
                return this;
            }

            /**
             * <p>The gateway services to be verified, including services that have recorded references to the target source and Kubernetes services that may be affected in the same gateway. The referencesSource field indicates whether a reference to the target source is recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;serviceId&quot;:&quot;svc-dc000000000000000001&quot;,&quot;name&quot;:&quot;httpbin&quot;,&quot;namespace&quot;:&quot;default&quot;,&quot;ports&quot;:[{&quot;name&quot;:&quot;http&quot;,&quot;port&quot;:80,&quot;protocol&quot;:&quot;HTTP&quot;}],&quot;referencesSource&quot;:true}]</p>
             */
            public Builder services(java.util.List<Services> services) {
                this.services = services;
                return this;
            }

            /**
             * <p>The target ACK source.</p>
             */
            public Builder source(Source source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The traffic interruption risks and the items to be verified by the user.</p>
             * 
             * <strong>example:</strong>
             * <p>The gateway services and routes will be retained. Verify the remaining ACK clusters provide Services with the same names, namespaces, and ports and have available backends. Affected routes may lose traffic or return 503.</p>
             */
            public Builder warning(String warning) {
                this.warning = warning;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
