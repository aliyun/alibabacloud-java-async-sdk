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
 * {@link CreateIstioGatewayRoutesRequest} extends {@link RequestModel}
 *
 * <p>CreateIstioGatewayRoutesRequest</p>
 */
public class CreateIstioGatewayRoutesRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GatewayRoute")
    private GatewayRoute gatewayRoute;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IstioGatewayName")
    private String istioGatewayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Priority")
    private Integer priority;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ServiceMeshId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceMeshId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    private CreateIstioGatewayRoutesRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.gatewayRoute = builder.gatewayRoute;
        this.istioGatewayName = builder.istioGatewayName;
        this.priority = builder.priority;
        this.serviceMeshId = builder.serviceMeshId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateIstioGatewayRoutesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return gatewayRoute
     */
    public GatewayRoute getGatewayRoute() {
        return this.gatewayRoute;
    }

    /**
     * @return istioGatewayName
     */
    public String getIstioGatewayName() {
        return this.istioGatewayName;
    }

    /**
     * @return priority
     */
    public Integer getPriority() {
        return this.priority;
    }

    /**
     * @return serviceMeshId
     */
    public String getServiceMeshId() {
        return this.serviceMeshId;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<CreateIstioGatewayRoutesRequest, Builder> {
        private String description; 
        private GatewayRoute gatewayRoute; 
        private String istioGatewayName; 
        private Integer priority; 
        private String serviceMeshId; 
        private Integer status; 

        private Builder() {
            super();
        } 

        private Builder(CreateIstioGatewayRoutesRequest request) {
            super(request);
            this.description = request.description;
            this.gatewayRoute = request.gatewayRoute;
            this.istioGatewayName = request.istioGatewayName;
            this.priority = request.priority;
            this.serviceMeshId = request.serviceMeshId;
            this.status = request.status;
        } 

        /**
         * <p>The description of the route.</p>
         * 
         * <strong>example:</strong>
         * <p>demo route</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The information about the gateway route.</p>
         */
        public Builder gatewayRoute(GatewayRoute gatewayRoute) {
            String gatewayRouteShrink = shrink(gatewayRoute, "GatewayRoute", "json");
            this.putBodyParameter("GatewayRoute", gatewayRouteShrink);
            this.gatewayRoute = gatewayRoute;
            return this;
        }

        /**
         * <p>The name of the ASM gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>ingressgateway</p>
         */
        public Builder istioGatewayName(String istioGatewayName) {
            this.putBodyParameter("IstioGatewayName", istioGatewayName);
            this.istioGatewayName = istioGatewayName;
            return this;
        }

        /**
         * <p>The priority of the route. A smaller integer indicates a higher priority.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder priority(Integer priority) {
            this.putBodyParameter("Priority", priority);
            this.priority = priority;
            return this;
        }

        /**
         * <p>The ID of the ASM instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c08ba3fd1e6484b0f8cc1ad8fe10d****</p>
         */
        public Builder serviceMeshId(String serviceMeshId) {
            this.putBodyParameter("ServiceMeshId", serviceMeshId);
            this.serviceMeshId = serviceMeshId;
            return this;
        }

        /**
         * <p>The status of the gateway route. Valid values:</p>
         * <ul>
         * <li><p><code>0</code>: online.</p>
         * </li>
         * <li><p><code>1</code>: offline.</p>
         * </li>
         * <li><p><code>2</code>: creation or update error.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.putBodyParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public CreateIstioGatewayRoutesRequest build() {
            return new CreateIstioGatewayRoutesRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Delegate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Namespace")
        private String namespace;

        private Delegate(Builder builder) {
            this.name = builder.name;
            this.namespace = builder.namespace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Delegate create() {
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

            private Builder(Delegate model) {
                this.name = model.name;
                this.namespace = model.namespace;
            } 

            /**
             * <p>The name.</p>
             * 
             * <strong>example:</strong>
             * <p>reviews</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            public Delegate build() {
                return new Delegate(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Percentage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private Percentage(Builder builder) {
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Percentage create() {
            return builder().build();
        }

        /**
         * @return value
         */
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private Float value; 

            private Builder() {
            } 

            private Builder(Percentage model) {
                this.value = model.value;
            } 

            /**
             * <p>The percentage of requests to abort with the specified error code, in decimals.</p>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public Percentage build() {
                return new Percentage(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Abort extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HttpStatus")
        private Integer httpStatus;

        @com.aliyun.core.annotation.NameInMap("Percentage")
        private Percentage percentage;

        private Abort(Builder builder) {
            this.httpStatus = builder.httpStatus;
            this.percentage = builder.percentage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Abort create() {
            return builder().build();
        }

        /**
         * @return httpStatus
         */
        public Integer getHttpStatus() {
            return this.httpStatus;
        }

        /**
         * @return percentage
         */
        public Percentage getPercentage() {
            return this.percentage;
        }

        public static final class Builder {
            private Integer httpStatus; 
            private Percentage percentage; 

            private Builder() {
            } 

            private Builder(Abort model) {
                this.httpStatus = model.httpStatus;
                this.percentage = model.percentage;
            } 

            /**
             * <p>The HTTP status code.</p>
             * 
             * <strong>example:</strong>
             * <p>400</p>
             */
            public Builder httpStatus(Integer httpStatus) {
                this.httpStatus = httpStatus;
                return this;
            }

            /**
             * <p>The percentage of requests to abort with the specified error code.</p>
             */
            public Builder percentage(Percentage percentage) {
                this.percentage = percentage;
                return this;
            }

            public Abort build() {
                return new Abort(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class DelayPercentage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private DelayPercentage(Builder builder) {
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DelayPercentage create() {
            return builder().build();
        }

        /**
         * @return value
         */
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private Float value; 

            private Builder() {
            } 

            private Builder(DelayPercentage model) {
                this.value = model.value;
            } 

            /**
             * <p>The percentage of requests to which the delay is injected, in decimals.</p>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public DelayPercentage build() {
                return new DelayPercentage(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Delay extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FixedDelay")
        private String fixedDelay;

        @com.aliyun.core.annotation.NameInMap("Percentage")
        private DelayPercentage percentage;

        private Delay(Builder builder) {
            this.fixedDelay = builder.fixedDelay;
            this.percentage = builder.percentage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Delay create() {
            return builder().build();
        }

        /**
         * @return fixedDelay
         */
        public String getFixedDelay() {
            return this.fixedDelay;
        }

        /**
         * @return percentage
         */
        public DelayPercentage getPercentage() {
            return this.percentage;
        }

        public static final class Builder {
            private String fixedDelay; 
            private DelayPercentage percentage; 

            private Builder() {
            } 

            private Builder(Delay model) {
                this.fixedDelay = model.fixedDelay;
                this.percentage = model.percentage;
            } 

            /**
             * <p>The fixed delay duration.</p>
             * 
             * <strong>example:</strong>
             * <p>5s</p>
             */
            public Builder fixedDelay(String fixedDelay) {
                this.fixedDelay = fixedDelay;
                return this;
            }

            /**
             * <p>The percentage of requests to which the delay is injected.</p>
             */
            public Builder percentage(DelayPercentage percentage) {
                this.percentage = percentage;
                return this;
            }

            public Delay build() {
                return new Delay(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Fault extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Abort")
        private Abort abort;

        @com.aliyun.core.annotation.NameInMap("Delay")
        private Delay delay;

        private Fault(Builder builder) {
            this.abort = builder.abort;
            this.delay = builder.delay;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Fault create() {
            return builder().build();
        }

        /**
         * @return abort
         */
        public Abort getAbort() {
            return this.abort;
        }

        /**
         * @return delay
         */
        public Delay getDelay() {
            return this.delay;
        }

        public static final class Builder {
            private Abort abort; 
            private Delay delay; 

            private Builder() {
            } 

            private Builder(Fault model) {
                this.abort = model.abort;
                this.delay = model.delay;
            } 

            /**
             * <p>Aborts a request in advance with a specified error code.</p>
             */
            public Builder abort(Abort abort) {
                this.abort = abort;
                return this;
            }

            /**
             * <p>The delay settings.</p>
             */
            public Builder delay(Delay delay) {
                this.delay = delay;
                return this;
            }

            public Fault build() {
                return new Fault(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class HTTPRedirect extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Authority")
        private String authority;

        @com.aliyun.core.annotation.NameInMap("RedirectCode")
        private Integer redirectCode;

        @com.aliyun.core.annotation.NameInMap("Uri")
        private String uri;

        private HTTPRedirect(Builder builder) {
            this.authority = builder.authority;
            this.redirectCode = builder.redirectCode;
            this.uri = builder.uri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HTTPRedirect create() {
            return builder().build();
        }

        /**
         * @return authority
         */
        public String getAuthority() {
            return this.authority;
        }

        /**
         * @return redirectCode
         */
        public Integer getRedirectCode() {
            return this.redirectCode;
        }

        /**
         * @return uri
         */
        public String getUri() {
            return this.uri;
        }

        public static final class Builder {
            private String authority; 
            private Integer redirectCode; 
            private String uri; 

            private Builder() {
            } 

            private Builder(HTTPRedirect model) {
                this.authority = model.authority;
                this.redirectCode = model.redirectCode;
                this.uri = model.uri;
            } 

            /**
             * <p>The value used to overwrite the <code>Authority/Host</code> part of the URL during redirection.</p>
             * 
             * <strong>example:</strong>
             * <p>newratings.default.svc.cluster.local</p>
             */
            public Builder authority(String authority) {
                this.authority = authority;
                return this;
            }

            /**
             * <p>The HTTP status code to use in the redirection response. The default response code is 301.</p>
             * 
             * <strong>example:</strong>
             * <p>301</p>
             */
            public Builder redirectCode(Integer redirectCode) {
                this.redirectCode = redirectCode;
                return this;
            }

            /**
             * <p>The value used to overwrite the path of the URL during redirection.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/getProductRatings</p>
             */
            public Builder uri(String uri) {
                this.uri = uri;
                return this;
            }

            public HTTPRedirect build() {
                return new HTTPRedirect(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Mirror extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Host")
        private String host;

        @com.aliyun.core.annotation.NameInMap("Subset")
        private String subset;

        private Mirror(Builder builder) {
            this.host = builder.host;
            this.subset = builder.subset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Mirror create() {
            return builder().build();
        }

        /**
         * @return host
         */
        public String getHost() {
            return this.host;
        }

        /**
         * @return subset
         */
        public String getSubset() {
            return this.subset;
        }

        public static final class Builder {
            private String host; 
            private String subset; 

            private Builder() {
            } 

            private Builder(Mirror model) {
                this.host = model.host;
                this.subset = model.subset;
            } 

            /**
             * <p>The name of the service in the service registry.</p>
             * 
             * <strong>example:</strong>
             * <p>reviews.default.svc.cluster.local</p>
             */
            public Builder host(String host) {
                this.host = host;
                return this;
            }

            /**
             * <p>The name of the subset in the service.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder subset(String subset) {
                this.subset = subset;
                return this;
            }

            public Mirror build() {
                return new Mirror(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class MirrorPercentage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Value")
        private Float value;

        private MirrorPercentage(Builder builder) {
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MirrorPercentage create() {
            return builder().build();
        }

        /**
         * @return value
         */
        public Float getValue() {
            return this.value;
        }

        public static final class Builder {
            private Float value; 

            private Builder() {
            } 

            private Builder(MirrorPercentage model) {
                this.value = model.value;
            } 

            /**
             * <p>The percentage of traffic to mirror, in decimals.</p>
             * 
             * <strong>example:</strong>
             * <p>0.2</p>
             */
            public Builder value(Float value) {
                this.value = value;
                return this;
            }

            public MirrorPercentage build() {
                return new MirrorPercentage(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class RetryRemoteLocalities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Value")
        private Boolean value;

        private RetryRemoteLocalities(Builder builder) {
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RetryRemoteLocalities create() {
            return builder().build();
        }

        /**
         * @return value
         */
        public Boolean getValue() {
            return this.value;
        }

        public static final class Builder {
            private Boolean value; 

            private Builder() {
            } 

            private Builder(RetryRemoteLocalities model) {
                this.value = model.value;
            } 

            /**
             * <p>A flag that specifies whether to retry requests to other localities. Valid values:</p>
             * <ul>
             * <li><p><code>true</code>: Retries requests to other localities.</p>
             * </li>
             * <li><p><code>false</code>: Does not retry requests to other localities.</p>
             * </li>
             * </ul>
             * <p>Default value: <code>false</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder value(Boolean value) {
                this.value = value;
                return this;
            }

            public RetryRemoteLocalities build() {
                return new RetryRemoteLocalities(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Retries extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Attempts")
        private Integer attempts;

        @com.aliyun.core.annotation.NameInMap("PerTryTimeout")
        private String perTryTimeout;

        @com.aliyun.core.annotation.NameInMap("RetryOn")
        private String retryOn;

        @com.aliyun.core.annotation.NameInMap("RetryRemoteLocalities")
        private RetryRemoteLocalities retryRemoteLocalities;

        private Retries(Builder builder) {
            this.attempts = builder.attempts;
            this.perTryTimeout = builder.perTryTimeout;
            this.retryOn = builder.retryOn;
            this.retryRemoteLocalities = builder.retryRemoteLocalities;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Retries create() {
            return builder().build();
        }

        /**
         * @return attempts
         */
        public Integer getAttempts() {
            return this.attempts;
        }

        /**
         * @return perTryTimeout
         */
        public String getPerTryTimeout() {
            return this.perTryTimeout;
        }

        /**
         * @return retryOn
         */
        public String getRetryOn() {
            return this.retryOn;
        }

        /**
         * @return retryRemoteLocalities
         */
        public RetryRemoteLocalities getRetryRemoteLocalities() {
            return this.retryRemoteLocalities;
        }

        public static final class Builder {
            private Integer attempts; 
            private String perTryTimeout; 
            private String retryOn; 
            private RetryRemoteLocalities retryRemoteLocalities; 

            private Builder() {
            } 

            private Builder(Retries model) {
                this.attempts = model.attempts;
                this.perTryTimeout = model.perTryTimeout;
                this.retryOn = model.retryOn;
                this.retryRemoteLocalities = model.retryRemoteLocalities;
            } 

            /**
             * <p>The number of retries allowed for a given request.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder attempts(Integer attempts) {
                this.attempts = attempts;
                return this;
            }

            /**
             * <p>The timeout period for each retry of a given request. Example: <code>5s</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>5s</p>
             */
            public Builder perTryTimeout(String perTryTimeout) {
                this.perTryTimeout = perTryTimeout;
                return this;
            }

            /**
             * <p>The condition that triggers a retry. Example: <code>connect-failure,refused-stream,503</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>connect-failure,refused-stream,503</p>
             */
            public Builder retryOn(String retryOn) {
                this.retryOn = retryOn;
                return this;
            }

            /**
             * <p>A flag that specifies whether to retry requests to other localities.</p>
             */
            public Builder retryRemoteLocalities(RetryRemoteLocalities retryRemoteLocalities) {
                this.retryRemoteLocalities = retryRemoteLocalities;
                return this;
            }

            public Retries build() {
                return new Retries(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Rewrite extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Authority")
        private String authority;

        @com.aliyun.core.annotation.NameInMap("Uri")
        private String uri;

        private Rewrite(Builder builder) {
            this.authority = builder.authority;
            this.uri = builder.uri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rewrite create() {
            return builder().build();
        }

        /**
         * @return authority
         */
        public String getAuthority() {
            return this.authority;
        }

        /**
         * @return uri
         */
        public String getUri() {
            return this.uri;
        }

        public static final class Builder {
            private String authority; 
            private String uri; 

            private Builder() {
            } 

            private Builder(Rewrite model) {
                this.authority = model.authority;
                this.uri = model.uri;
            } 

            /**
             * <p>The value used to rewrite the Authority or Host header.</p>
             * 
             * <strong>example:</strong>
             * <p>newratings.default.svc.cluster.local</p>
             */
            public Builder authority(String authority) {
                this.authority = authority;
                return this;
            }

            /**
             * <p>The value used to rewrite the path or prefix of the URI.</p>
             * 
             * <strong>example:</strong>
             * <p>/v1/getProductRatings</p>
             */
            public Builder uri(String uri) {
                this.uri = uri;
                return this;
            }

            public Rewrite build() {
                return new Rewrite(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class HTTPAdvancedOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Delegate")
        private Delegate delegate;

        @com.aliyun.core.annotation.NameInMap("Fault")
        private Fault fault;

        @com.aliyun.core.annotation.NameInMap("HTTPRedirect")
        private HTTPRedirect HTTPRedirect;

        @com.aliyun.core.annotation.NameInMap("Mirror")
        private Mirror mirror;

        @com.aliyun.core.annotation.NameInMap("MirrorPercentage")
        private MirrorPercentage mirrorPercentage;

        @com.aliyun.core.annotation.NameInMap("Retries")
        private Retries retries;

        @com.aliyun.core.annotation.NameInMap("Rewrite")
        private Rewrite rewrite;

        @com.aliyun.core.annotation.NameInMap("Timeout")
        private String timeout;

        private HTTPAdvancedOptions(Builder builder) {
            this.delegate = builder.delegate;
            this.fault = builder.fault;
            this.HTTPRedirect = builder.HTTPRedirect;
            this.mirror = builder.mirror;
            this.mirrorPercentage = builder.mirrorPercentage;
            this.retries = builder.retries;
            this.rewrite = builder.rewrite;
            this.timeout = builder.timeout;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HTTPAdvancedOptions create() {
            return builder().build();
        }

        /**
         * @return delegate
         */
        public Delegate getDelegate() {
            return this.delegate;
        }

        /**
         * @return fault
         */
        public Fault getFault() {
            return this.fault;
        }

        /**
         * @return HTTPRedirect
         */
        public HTTPRedirect getHTTPRedirect() {
            return this.HTTPRedirect;
        }

        /**
         * @return mirror
         */
        public Mirror getMirror() {
            return this.mirror;
        }

        /**
         * @return mirrorPercentage
         */
        public MirrorPercentage getMirrorPercentage() {
            return this.mirrorPercentage;
        }

        /**
         * @return retries
         */
        public Retries getRetries() {
            return this.retries;
        }

        /**
         * @return rewrite
         */
        public Rewrite getRewrite() {
            return this.rewrite;
        }

        /**
         * @return timeout
         */
        public String getTimeout() {
            return this.timeout;
        }

        public static final class Builder {
            private Delegate delegate; 
            private Fault fault; 
            private HTTPRedirect HTTPRedirect; 
            private Mirror mirror; 
            private MirrorPercentage mirrorPercentage; 
            private Retries retries; 
            private Rewrite rewrite; 
            private String timeout; 

            private Builder() {
            } 

            private Builder(HTTPAdvancedOptions model) {
                this.delegate = model.delegate;
                this.fault = model.fault;
                this.HTTPRedirect = model.HTTPRedirect;
                this.mirror = model.mirror;
                this.mirrorPercentage = model.mirrorPercentage;
                this.retries = model.retries;
                this.rewrite = model.rewrite;
                this.timeout = model.timeout;
            } 

            /**
             * <p>The virtual service to which traffic is delegated.</p>
             */
            public Builder delegate(Delegate delegate) {
                this.delegate = delegate;
                return this;
            }

            /**
             * <p>The fault injection settings.</p>
             */
            public Builder fault(Fault fault) {
                this.fault = fault;
                return this;
            }

            /**
             * <p>The HTTP redirection.</p>
             */
            public Builder HTTPRedirect(HTTPRedirect HTTPRedirect) {
                this.HTTPRedirect = HTTPRedirect;
                return this;
            }

            /**
             * <p>Mirrors HTTP traffic to another destination in addition to forwarding the requests to the intended destination.</p>
             */
            public Builder mirror(Mirror mirror) {
                this.mirror = mirror;
                return this;
            }

            /**
             * <p>The percentage of traffic to mirror.</p>
             */
            public Builder mirrorPercentage(MirrorPercentage mirrorPercentage) {
                this.mirrorPercentage = mirrorPercentage;
                return this;
            }

            /**
             * <p>The request retry configuration.</p>
             */
            public Builder retries(Retries retries) {
                this.retries = retries;
                return this;
            }

            /**
             * <p>The request rewrite rule.</p>
             */
            public Builder rewrite(Rewrite rewrite) {
                this.rewrite = rewrite;
                return this;
            }

            /**
             * <p>The timeout period.</p>
             * 
             * <strong>example:</strong>
             * <p>5s</p>
             */
            public Builder timeout(String timeout) {
                this.timeout = timeout;
                return this;
            }

            public HTTPAdvancedOptions build() {
                return new HTTPAdvancedOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Headers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MatchingContent")
        private String matchingContent;

        @com.aliyun.core.annotation.NameInMap("MatchingMode")
        private String matchingMode;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Headers(Builder builder) {
            this.matchingContent = builder.matchingContent;
            this.matchingMode = builder.matchingMode;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Headers create() {
            return builder().build();
        }

        /**
         * @return matchingContent
         */
        public String getMatchingContent() {
            return this.matchingContent;
        }

        /**
         * @return matchingMode
         */
        public String getMatchingMode() {
            return this.matchingMode;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String matchingContent; 
            private String matchingMode; 
            private String name; 

            private Builder() {
            } 

            private Builder(Headers model) {
                this.matchingContent = model.matchingContent;
                this.matchingMode = model.matchingMode;
                this.name = model.name;
            } 

            /**
             * <p>The content to match in the header.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder matchingContent(String matchingContent) {
                this.matchingContent = matchingContent;
                return this;
            }

            /**
             * <p>The matching mode for the header value. Valid values:</p>
             * <ul>
             * <li><p><code>exact</code>: exact match.</p>
             * </li>
             * <li><p><code>prefix</code>: prefix match.</p>
             * </li>
             * <li><p><code>regex</code>: regular expression match.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>exact</p>
             */
            public Builder matchingMode(String matchingMode) {
                this.matchingMode = matchingMode;
                return this;
            }

            /**
             * <p>The key of the header to match.</p>
             * 
             * <strong>example:</strong>
             * <p>x-request-id</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Headers build() {
                return new Headers(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class TLSMatchAttributes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SNIHosts")
        private java.util.List<String> SNIHosts;

        @com.aliyun.core.annotation.NameInMap("TLSPort")
        private Integer TLSPort;

        private TLSMatchAttributes(Builder builder) {
            this.SNIHosts = builder.SNIHosts;
            this.TLSPort = builder.TLSPort;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TLSMatchAttributes create() {
            return builder().build();
        }

        /**
         * @return SNIHosts
         */
        public java.util.List<String> getSNIHosts() {
            return this.SNIHosts;
        }

        /**
         * @return TLSPort
         */
        public Integer getTLSPort() {
            return this.TLSPort;
        }

        public static final class Builder {
            private java.util.List<String> SNIHosts; 
            private Integer TLSPort; 

            private Builder() {
            } 

            private Builder(TLSMatchAttributes model) {
                this.SNIHosts = model.SNIHosts;
                this.TLSPort = model.TLSPort;
            } 

            /**
             * <p>The list of SNI values.</p>
             */
            public Builder SNIHosts(java.util.List<String> SNIHosts) {
                this.SNIHosts = SNIHosts;
                return this;
            }

            /**
             * <p>The TLS port.</p>
             * 
             * <strong>example:</strong>
             * <p>443</p>
             */
            public Builder TLSPort(Integer TLSPort) {
                this.TLSPort = TLSPort;
                return this;
            }

            public TLSMatchAttributes build() {
                return new TLSMatchAttributes(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class URI extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MatchingContent")
        private String matchingContent;

        @com.aliyun.core.annotation.NameInMap("MatchingMode")
        private String matchingMode;

        private URI(Builder builder) {
            this.matchingContent = builder.matchingContent;
            this.matchingMode = builder.matchingMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static URI create() {
            return builder().build();
        }

        /**
         * @return matchingContent
         */
        public String getMatchingContent() {
            return this.matchingContent;
        }

        /**
         * @return matchingMode
         */
        public String getMatchingMode() {
            return this.matchingMode;
        }

        public static final class Builder {
            private String matchingContent; 
            private String matchingMode; 

            private Builder() {
            } 

            private Builder(URI model) {
                this.matchingContent = model.matchingContent;
                this.matchingMode = model.matchingMode;
            } 

            /**
             * <p>The content to match.</p>
             * 
             * <strong>example:</strong>
             * <p>/ratings/v2/</p>
             */
            public Builder matchingContent(String matchingContent) {
                this.matchingContent = matchingContent;
                return this;
            }

            /**
             * <p>The matching mode for the route rule. Valid values:</p>
             * <ul>
             * <li><p><code>exact</code>: exact match.</p>
             * </li>
             * <li><p><code>prefix</code>: prefix match.</p>
             * </li>
             * <li><p><code>regex</code>: regular expression match.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>prefix</p>
             */
            public Builder matchingMode(String matchingMode) {
                this.matchingMode = matchingMode;
                return this;
            }

            public URI build() {
                return new URI(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class MatchRequest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Headers")
        private java.util.List<Headers> headers;

        @com.aliyun.core.annotation.NameInMap("Ports")
        private java.util.List<Integer> ports;

        @com.aliyun.core.annotation.NameInMap("TLSMatchAttributes")
        private java.util.List<TLSMatchAttributes> TLSMatchAttributes;

        @com.aliyun.core.annotation.NameInMap("URI")
        private URI URI;

        private MatchRequest(Builder builder) {
            this.headers = builder.headers;
            this.ports = builder.ports;
            this.TLSMatchAttributes = builder.TLSMatchAttributes;
            this.URI = builder.URI;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MatchRequest create() {
            return builder().build();
        }

        /**
         * @return headers
         */
        public java.util.List<Headers> getHeaders() {
            return this.headers;
        }

        /**
         * @return ports
         */
        public java.util.List<Integer> getPorts() {
            return this.ports;
        }

        /**
         * @return TLSMatchAttributes
         */
        public java.util.List<TLSMatchAttributes> getTLSMatchAttributes() {
            return this.TLSMatchAttributes;
        }

        /**
         * @return URI
         */
        public URI getURI() {
            return this.URI;
        }

        public static final class Builder {
            private java.util.List<Headers> headers; 
            private java.util.List<Integer> ports; 
            private java.util.List<TLSMatchAttributes> TLSMatchAttributes; 
            private URI URI; 

            private Builder() {
            } 

            private Builder(MatchRequest model) {
                this.headers = model.headers;
                this.ports = model.ports;
                this.TLSMatchAttributes = model.TLSMatchAttributes;
                this.URI = model.URI;
            } 

            /**
             * <p>The list of request headers to match.</p>
             */
            public Builder headers(java.util.List<Headers> headers) {
                this.headers = headers;
                return this;
            }

            /**
             * <p>The list of Layer 4 destination ports.</p>
             */
            public Builder ports(java.util.List<Integer> ports) {
                this.ports = ports;
                return this;
            }

            /**
             * <p>The list of TLS connection matching attributes.</p>
             */
            public Builder TLSMatchAttributes(java.util.List<TLSMatchAttributes> TLSMatchAttributes) {
                this.TLSMatchAttributes = TLSMatchAttributes;
                return this;
            }

            /**
             * <p>The URI matching rule.</p>
             */
            public Builder URI(URI URI) {
                this.URI = URI;
                return this;
            }

            public MatchRequest build() {
                return new MatchRequest(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Port extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Number")
        private Integer number;

        private Port(Builder builder) {
            this.number = builder.number;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Port create() {
            return builder().build();
        }

        /**
         * @return number
         */
        public Integer getNumber() {
            return this.number;
        }

        public static final class Builder {
            private Integer number; 

            private Builder() {
            } 

            private Builder(Port model) {
                this.number = model.number;
            } 

            /**
             * <p>The port number.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder number(Integer number) {
                this.number = number;
                return this;
            }

            public Port build() {
                return new Port(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class Destination extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Host")
        private String host;

        @com.aliyun.core.annotation.NameInMap("Port")
        private Port port;

        @com.aliyun.core.annotation.NameInMap("Subset")
        private String subset;

        private Destination(Builder builder) {
            this.host = builder.host;
            this.port = builder.port;
            this.subset = builder.subset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Destination create() {
            return builder().build();
        }

        /**
         * @return host
         */
        public String getHost() {
            return this.host;
        }

        /**
         * @return port
         */
        public Port getPort() {
            return this.port;
        }

        /**
         * @return subset
         */
        public String getSubset() {
            return this.subset;
        }

        public static final class Builder {
            private String host; 
            private Port port; 
            private String subset; 

            private Builder() {
            } 

            private Builder(Destination model) {
                this.host = model.host;
                this.port = model.port;
                this.subset = model.subset;
            } 

            /**
             * <p>The name of the service in the service registry.</p>
             * 
             * <strong>example:</strong>
             * <p>reviews</p>
             */
            public Builder host(String host) {
                this.host = host;
                return this;
            }

            /**
             * <p>The port.</p>
             */
            public Builder port(Port port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The name of the subset in the service.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder subset(String subset) {
                this.subset = subset;
                return this;
            }

            public Destination build() {
                return new Destination(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class RouteDestinations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Destination")
        private Destination destination;

        @com.aliyun.core.annotation.NameInMap("Weight")
        private Integer weight;

        private RouteDestinations(Builder builder) {
            this.destination = builder.destination;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RouteDestinations create() {
            return builder().build();
        }

        /**
         * @return destination
         */
        public Destination getDestination() {
            return this.destination;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private Destination destination; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(RouteDestinations model) {
                this.destination = model.destination;
                this.weight = model.weight;
            } 

            /**
             * <p>The destination that uniquely identifies the service instance to which requests or connections are forwarded.</p>
             */
            public Builder destination(Destination destination) {
                this.destination = destination;
                return this;
            }

            /**
             * <p>The weight of the service subset.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public RouteDestinations build() {
                return new RouteDestinations(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateIstioGatewayRoutesRequest} extends {@link TeaModel}
     *
     * <p>CreateIstioGatewayRoutesRequest</p>
     */
    public static class GatewayRoute extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Domains")
        private java.util.List<String> domains;

        @com.aliyun.core.annotation.NameInMap("HTTPAdvancedOptions")
        private HTTPAdvancedOptions HTTPAdvancedOptions;

        @com.aliyun.core.annotation.NameInMap("MatchRequest")
        private MatchRequest matchRequest;

        @com.aliyun.core.annotation.NameInMap("Namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("RawVSRoute")
        private Object rawVSRoute;

        @com.aliyun.core.annotation.NameInMap("RouteDestinations")
        private java.util.List<RouteDestinations> routeDestinations;

        @com.aliyun.core.annotation.NameInMap("RouteName")
        private String routeName;

        @com.aliyun.core.annotation.NameInMap("RouteType")
        private String routeType;

        private GatewayRoute(Builder builder) {
            this.domains = builder.domains;
            this.HTTPAdvancedOptions = builder.HTTPAdvancedOptions;
            this.matchRequest = builder.matchRequest;
            this.namespace = builder.namespace;
            this.rawVSRoute = builder.rawVSRoute;
            this.routeDestinations = builder.routeDestinations;
            this.routeName = builder.routeName;
            this.routeType = builder.routeType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GatewayRoute create() {
            return builder().build();
        }

        /**
         * @return domains
         */
        public java.util.List<String> getDomains() {
            return this.domains;
        }

        /**
         * @return HTTPAdvancedOptions
         */
        public HTTPAdvancedOptions getHTTPAdvancedOptions() {
            return this.HTTPAdvancedOptions;
        }

        /**
         * @return matchRequest
         */
        public MatchRequest getMatchRequest() {
            return this.matchRequest;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        /**
         * @return rawVSRoute
         */
        public Object getRawVSRoute() {
            return this.rawVSRoute;
        }

        /**
         * @return routeDestinations
         */
        public java.util.List<RouteDestinations> getRouteDestinations() {
            return this.routeDestinations;
        }

        /**
         * @return routeName
         */
        public String getRouteName() {
            return this.routeName;
        }

        /**
         * @return routeType
         */
        public String getRouteType() {
            return this.routeType;
        }

        public static final class Builder {
            private java.util.List<String> domains; 
            private HTTPAdvancedOptions HTTPAdvancedOptions; 
            private MatchRequest matchRequest; 
            private String namespace; 
            private Object rawVSRoute; 
            private java.util.List<RouteDestinations> routeDestinations; 
            private String routeName; 
            private String routeType; 

            private Builder() {
            } 

            private Builder(GatewayRoute model) {
                this.domains = model.domains;
                this.HTTPAdvancedOptions = model.HTTPAdvancedOptions;
                this.matchRequest = model.matchRequest;
                this.namespace = model.namespace;
                this.rawVSRoute = model.rawVSRoute;
                this.routeDestinations = model.routeDestinations;
                this.routeName = model.routeName;
                this.routeType = model.routeType;
            } 

            /**
             * <p>The list of requested domain names.</p>
             */
            public Builder domains(java.util.List<String> domains) {
                this.domains = domains;
                return this;
            }

            /**
             * <p>The advanced options for HTTP routing.</p>
             */
            public Builder HTTPAdvancedOptions(HTTPAdvancedOptions HTTPAdvancedOptions) {
                this.HTTPAdvancedOptions = HTTPAdvancedOptions;
                return this;
            }

            /**
             * <p>The route matching rule.</p>
             */
            public Builder matchRequest(MatchRequest matchRequest) {
                this.matchRequest = matchRequest;
                return this;
            }

            /**
             * <p>The namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>A JSON string that corresponds to the three route types in a virtual service. It provides an entry point for advanced configurations. These configurations overwrite the settings of RouteName, RouteType, MatchRequest, and HTTPAdvancedOptions.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *   &quot;http&quot;: {
             *     &quot;route&quot;: [
             *       {
             *         &quot;destination&quot;: {
             *           &quot;host&quot;: &quot;httpbin&quot;
             *         }
             *       }
             *     ],
             *     &quot;name&quot;: &quot;httpbin&quot;,
             *     &quot;match&quot;: [
             *       {
             *         &quot;uri&quot;: {
             *           &quot;prefix&quot;: &quot;/&quot;
             *         }
             *       }
             *     ],
             *     &quot;fault&quot;: {
             *       &quot;delay&quot;: {
             *         &quot;fixedDelay&quot;: &quot;2s&quot;,
             *         &quot;percentage&quot;: {
             *           &quot;value&quot;: 70
             *         }
             *       }
             *     }
             *   }
             * }</p>
             */
            public Builder rawVSRoute(Object rawVSRoute) {
                this.rawVSRoute = rawVSRoute;
                return this;
            }

            /**
             * <p>The list of weighted destinations for the Layer 4 routing rule.</p>
             */
            public Builder routeDestinations(java.util.List<RouteDestinations> routeDestinations) {
                this.routeDestinations = routeDestinations;
                return this;
            }

            /**
             * <p>The name of the route.</p>
             * 
             * <strong>example:</strong>
             * <p>reviews-v2-routes</p>
             */
            public Builder routeName(String routeName) {
                this.routeName = routeName;
                return this;
            }

            /**
             * <p>The route type. Valid values: <code>HTTP</code>, <code>TLS</code>, and <code>TCP</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder routeType(String routeType) {
                this.routeType = routeType;
                return this;
            }

            public GatewayRoute build() {
                return new GatewayRoute(this);
            } 

        } 

    }
}
