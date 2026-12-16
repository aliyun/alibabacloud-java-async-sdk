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
 * {@link DetectHttpApiConflictsRequest} extends {@link RequestModel}
 *
 * <p>DetectHttpApiConflictsRequest</p>
 */
public class DetectHttpApiConflictsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("httpApiId")
    private String httpApiId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("restApiConfig")
    private RestApiConfig restApiConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("routeId")
    private String routeId;

    private DetectHttpApiConflictsRequest(Builder builder) {
        super(builder);
        this.httpApiId = builder.httpApiId;
        this.restApiConfig = builder.restApiConfig;
        this.routeId = builder.routeId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DetectHttpApiConflictsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return httpApiId
     */
    public String getHttpApiId() {
        return this.httpApiId;
    }

    /**
     * @return restApiConfig
     */
    public RestApiConfig getRestApiConfig() {
        return this.restApiConfig;
    }

    /**
     * @return routeId
     */
    public String getRouteId() {
        return this.routeId;
    }

    public static final class Builder extends Request.Builder<DetectHttpApiConflictsRequest, Builder> {
        private String httpApiId; 
        private RestApiConfig restApiConfig; 
        private String routeId; 

        private Builder() {
            super();
        } 

        private Builder(DetectHttpApiConflictsRequest request) {
            super(request);
            this.httpApiId = request.httpApiId;
            this.restApiConfig = request.restApiConfig;
            this.routeId = request.routeId;
        } 

        /**
         * <p>The ID of the HTTP, WebSocket, or REST API to be checked.</p>
         * 
         * <strong>example:</strong>
         * <p>api-cr68g1dlhtgm31f***</p>
         */
        public Builder httpApiId(String httpApiId) {
            this.putPathParameter("httpApiId", httpApiId);
            this.httpApiId = httpApiId;
            return this;
        }

        /**
         * <p>The conflict detection configuration before a REST API is published. When checking the current version, you can use gatewayId to specify the target gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;gatewayId&quot;:&quot;gw-cr68g1dlhtgm31f***&quot;}</p>
         */
        public Builder restApiConfig(RestApiConfig restApiConfig) {
            this.putBodyParameter("restApiConfig", restApiConfig);
            this.restApiConfig = restApiConfig;
            return this;
        }

        /**
         * <p>The ID of the route to be checked. Specify this parameter when checking an HTTP or WebSocket route. The route must belong to the API specified by the httpApiId path parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>hr-cr82undlhtgrlejg***</p>
         */
        public Builder routeId(String routeId) {
            this.putBodyParameter("routeId", routeId);
            this.routeId = routeId;
            return this;
        }

        @Override
        public DetectHttpApiConflictsRequest build() {
            return new DetectHttpApiConflictsRequest(this);
        } 

    } 

    /**
     * 
     * {@link DetectHttpApiConflictsRequest} extends {@link TeaModel}
     *
     * <p>DetectHttpApiConflictsRequest</p>
     */
    public static class ServiceConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("match")
        private HttpApiBackendMatchConditions match;

        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("weight")
        private Integer weight;

        private ServiceConfigs(Builder builder) {
            this.match = builder.match;
            this.port = builder.port;
            this.protocol = builder.protocol;
            this.serviceId = builder.serviceId;
            this.version = builder.version;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServiceConfigs create() {
            return builder().build();
        }

        /**
         * @return match
         */
        public HttpApiBackendMatchConditions getMatch() {
            return this.match;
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

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private HttpApiBackendMatchConditions match; 
            private Integer port; 
            private String protocol; 
            private String serviceId; 
            private String version; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(ServiceConfigs model) {
                this.match = model.match;
                this.port = model.port;
                this.protocol = model.protocol;
                this.serviceId = model.serviceId;
                this.version = model.version;
                this.weight = model.weight;
            } 

            /**
             * <p>The matching condition used to select the backend when traffic is distributed based on request content. For example, <code>{&quot;default&quot;:true}</code> indicates that this backend is used when no other conditions are met.</p>
             */
            public Builder match(HttpApiBackendMatchConditions match) {
                this.match = match;
                return this;
            }

            /**
             * <p>The port number of the backend service. Omit this parameter when the service uses a dynamic port.</p>
             * 
             * <strong>example:</strong>
             * <p>8080</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The protocol used to access the backend service. Valid values: HTTP and HTTPS.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The ID of the backend service.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-cr6pk4tlhtgm58e***</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            /**
             * <p>The version identifier of the backend service.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The weight of the service when traffic is distributed by ratio. Valid values: 1 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>49</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public ServiceConfigs build() {
                return new ServiceConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link DetectHttpApiConflictsRequest} extends {@link TeaModel}
     *
     * <p>DetectHttpApiConflictsRequest</p>
     */
    public static class RestApiConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("backendScene")
        private String backendScene;

        @com.aliyun.core.annotation.NameInMap("customDomainIds")
        private java.util.List<String> customDomainIds;

        @com.aliyun.core.annotation.NameInMap("environmentId")
        private String environmentId;

        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("serviceConfigs")
        private java.util.List<ServiceConfigs> serviceConfigs;

        private RestApiConfig(Builder builder) {
            this.backendScene = builder.backendScene;
            this.customDomainIds = builder.customDomainIds;
            this.environmentId = builder.environmentId;
            this.gatewayId = builder.gatewayId;
            this.serviceConfigs = builder.serviceConfigs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RestApiConfig create() {
            return builder().build();
        }

        /**
         * @return backendScene
         */
        public String getBackendScene() {
            return this.backendScene;
        }

        /**
         * @return customDomainIds
         */
        public java.util.List<String> getCustomDomainIds() {
            return this.customDomainIds;
        }

        /**
         * @return environmentId
         */
        public String getEnvironmentId() {
            return this.environmentId;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return serviceConfigs
         */
        public java.util.List<ServiceConfigs> getServiceConfigs() {
            return this.serviceConfigs;
        }

        public static final class Builder {
            private String backendScene; 
            private java.util.List<String> customDomainIds; 
            private String environmentId; 
            private String gatewayId; 
            private java.util.List<ServiceConfigs> serviceConfigs; 

            private Builder() {
            } 

            private Builder(RestApiConfig model) {
                this.backendScene = model.backendScene;
                this.customDomainIds = model.customDomainIds;
                this.environmentId = model.environmentId;
                this.gatewayId = model.gatewayId;
                this.serviceConfigs = model.serviceConfigs;
            } 

            /**
             * <p>The backend service scenario. For example, SingleService indicates a single service. Route conflict dry runs are performed based on route matching rules. You do not need to pass the backend service scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>SingleService</p>
             */
            public Builder backendScene(String backendScene) {
                this.backendScene = backendScene;
                return this;
            }

            /**
             * <p>The list of custom domain name IDs. When using gatewayId for a dry run, you can omit this field. The server reads the domain name configuration saved for the API in the target environment.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;d-cr62ts5lhtglnum***&quot;]</p>
             */
            public Builder customDomainIds(java.util.List<String> customDomainIds) {
                this.customDomainIds = customDomainIds;
                return this;
            }

            /**
             * <p>The environment ID. When checking the current version, use gatewayId to locate the default environment of the gateway. Specifying only this environmentId cannot locate the detection target.</p>
             * 
             * <strong>example:</strong>
             * <p>env-cquqsollhtg***</p>
             */
            public Builder environmentId(String environmentId) {
                this.environmentId = environmentId;
                return this;
            }

            /**
             * <p>The ID of the target gateway instance. If only the gateway ID is provided, the server uses the only valid default environment of the gateway. If the default environment cannot be found or multiple default environments exist, the request fails.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-cr68g1dlhtgm31f***</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The list of backend service configurations. You do not need to specify this list for a conflict dry run, and the backend services of the API are not modified through this list.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;serviceId&quot;:&quot;svc-cr6pk4tlhtgm58e***&quot;,&quot;protocol&quot;:&quot;HTTP&quot;,&quot;port&quot;:8080,&quot;match&quot;:{&quot;default&quot;:true}}]</p>
             */
            public Builder serviceConfigs(java.util.List<ServiceConfigs> serviceConfigs) {
                this.serviceConfigs = serviceConfigs;
                return this;
            }

            public RestApiConfig build() {
                return new RestApiConfig(this);
            } 

        } 

    }
}
