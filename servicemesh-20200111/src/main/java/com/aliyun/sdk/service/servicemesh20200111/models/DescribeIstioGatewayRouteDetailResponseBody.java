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
 * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
 */
public class DescribeIstioGatewayRouteDetailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("Namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("Priority")
    private Integer priority;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RouteDetail")
    private RouteDetail routeDetail;

    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    private DescribeIstioGatewayRouteDetailResponseBody(Builder builder) {
        this.description = builder.description;
        this.namespace = builder.namespace;
        this.priority = builder.priority;
        this.requestId = builder.requestId;
        this.routeDetail = builder.routeDetail;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeIstioGatewayRouteDetailResponseBody create() {
        return builder().build();
    }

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
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return priority
     */
    public Integer getPriority() {
        return this.priority;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return routeDetail
     */
    public RouteDetail getRouteDetail() {
        return this.routeDetail;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String description; 
        private String namespace; 
        private Integer priority; 
        private String requestId; 
        private RouteDetail routeDetail; 
        private Integer status; 

        private Builder() {
        } 

        private Builder(DescribeIstioGatewayRouteDetailResponseBody model) {
            this.description = model.description;
            this.namespace = model.namespace;
            this.priority = model.priority;
            this.requestId = model.requestId;
            this.routeDetail = model.routeDetail;
            this.status = model.status;
        } 

        /**
         * <p>The description of the routing rule.</p>
         * 
         * <strong>example:</strong>
         * <p>demo route</p>
         */
        public Builder description(String description) {
            this.description = description;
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
         * <p>The route priority. The smaller the integer, the higher the priority.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder priority(Integer priority) {
            this.priority = priority;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>31d3a0f0-07ed-4f6e-9004-1804498c****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The details of the routing rule.</p>
         */
        public Builder routeDetail(RouteDetail routeDetail) {
            this.routeDetail = routeDetail;
            return this;
        }

        /**
         * <p>The status of the gateway routing rule. Valid values:</p>
         * <ul>
         * <li><p><code>0</code>: The routing rule is published.</p>
         * </li>
         * <li><p><code>1</code>: The routing rule is unpublished.</p>
         * </li>
         * <li><p><code>2</code>: An error occurred when the routing rule was created or updated.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.status = status;
            return this;
        }

        public DescribeIstioGatewayRouteDetailResponseBody build() {
            return new DescribeIstioGatewayRouteDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The percentage of requests to be aborted, specified as a decimal.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The percentage of requests to be aborted with the provided error code.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The percentage of requests to which the delay is injected, specified as a decimal.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
     */
    public static class Delay extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExponentialDelay")
        private String exponentialDelay;

        @com.aliyun.core.annotation.NameInMap("FixedDelay")
        private String fixedDelay;

        @com.aliyun.core.annotation.NameInMap("Percentage")
        private DelayPercentage percentage;

        private Delay(Builder builder) {
            this.exponentialDelay = builder.exponentialDelay;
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
         * @return exponentialDelay
         */
        public String getExponentialDelay() {
            return this.exponentialDelay;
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
            private String exponentialDelay; 
            private String fixedDelay; 
            private DelayPercentage percentage; 

            private Builder() {
            } 

            private Builder(Delay model) {
                this.exponentialDelay = model.exponentialDelay;
                this.fixedDelay = model.fixedDelay;
                this.percentage = model.percentage;
            } 

            /**
             * <p>The exponential delay. The wait time is 2 raised to the power of the input value.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder exponentialDelay(String exponentialDelay) {
                this.exponentialDelay = exponentialDelay;
                return this;
            }

            /**
             * <p>The fixed delay time.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>Aborts a request in advance with a pre-specified error code.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The value used to overwrite the authority or host of the URL during redirection.</p>
             * 
             * <strong>example:</strong>
             * <p>newratings.default.svc.cluster.local</p>
             */
            public Builder authority(String authority) {
                this.authority = authority;
                return this;
            }

            /**
             * <p>The HTTP status code to use in the redirection response. The default is 301.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The name of the service subset.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The percentage of traffic to mirror, specified as a decimal.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>Specifies whether to retry requests to other localities. Valid values:</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The timeout period for each retry.</p>
             * 
             * <strong>example:</strong>
             * <p>2s</p>
             */
            public Builder perTryTimeout(String perTryTimeout) {
                this.perTryTimeout = perTryTimeout;
                return this;
            }

            /**
             * <p>The condition for a retry, such as <code>connect-failure,refused-stream,503</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>connect-failure,refused-stream,503</p>
             */
            public Builder retryOn(String retryOn) {
                this.retryOn = retryOn;
                return this;
            }

            /**
             * <p>The settings for retrying requests to other localities.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The proxy for the virtual service traffic.</p>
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
             * <p>The virtual service rewrite.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The list of Server Name Indication (SNI) hosts.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The matching mode for the routing rule. Valid values:</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The list of ports.</p>
             */
            public Builder ports(java.util.List<Integer> ports) {
                this.ports = ports;
                return this;
            }

            /**
             * <p>The list of Transport Layer Security (TLS) connection matching attributes.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The port on the host to be addressed.</p>
             * 
             * <strong>example:</strong>
             * <p>443</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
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
             * <p>The list of ports.</p>
             */
            public Builder port(Port port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The name of the service subset.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
     */
    public static class HeadersRequest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Add")
        private java.util.Map<String, ?> add;

        @com.aliyun.core.annotation.NameInMap("Remove")
        private java.util.List<String> remove;

        @com.aliyun.core.annotation.NameInMap("Set")
        private java.util.Map<String, String> set;

        private HeadersRequest(Builder builder) {
            this.add = builder.add;
            this.remove = builder.remove;
            this.set = builder.set;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HeadersRequest create() {
            return builder().build();
        }

        /**
         * @return add
         */
        public java.util.Map<String, ?> getAdd() {
            return this.add;
        }

        /**
         * @return remove
         */
        public java.util.List<String> getRemove() {
            return this.remove;
        }

        /**
         * @return set
         */
        public java.util.Map<String, String> getSet() {
            return this.set;
        }

        public static final class Builder {
            private java.util.Map<String, ?> add; 
            private java.util.List<String> remove; 
            private java.util.Map<String, String> set; 

            private Builder() {
            } 

            private Builder(HeadersRequest model) {
                this.add = model.add;
                this.remove = model.remove;
                this.set = model.set;
            } 

            /**
             * <p>Adds a value to the header.</p>
             */
            public Builder add(java.util.Map<String, ?> add) {
                this.add = add;
                return this;
            }

            /**
             * <p>The values to remove from the header.</p>
             */
            public Builder remove(java.util.List<String> remove) {
                this.remove = remove;
                return this;
            }

            /**
             * <p>Overwrites the header specified by the key with the given value.</p>
             */
            public Builder set(java.util.Map<String, String> set) {
                this.set = set;
                return this;
            }

            public HeadersRequest build() {
                return new HeadersRequest(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
     */
    public static class HeadersResponse extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Add")
        private java.util.Map<String, ?> add;

        @com.aliyun.core.annotation.NameInMap("Remove")
        private java.util.List<String> remove;

        @com.aliyun.core.annotation.NameInMap("Set")
        private java.util.Map<String, ?> set;

        private HeadersResponse(Builder builder) {
            this.add = builder.add;
            this.remove = builder.remove;
            this.set = builder.set;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HeadersResponse create() {
            return builder().build();
        }

        /**
         * @return add
         */
        public java.util.Map<String, ?> getAdd() {
            return this.add;
        }

        /**
         * @return remove
         */
        public java.util.List<String> getRemove() {
            return this.remove;
        }

        /**
         * @return set
         */
        public java.util.Map<String, ?> getSet() {
            return this.set;
        }

        public static final class Builder {
            private java.util.Map<String, ?> add; 
            private java.util.List<String> remove; 
            private java.util.Map<String, ?> set; 

            private Builder() {
            } 

            private Builder(HeadersResponse model) {
                this.add = model.add;
                this.remove = model.remove;
                this.set = model.set;
            } 

            /**
             * <p>Adds a value to the header.</p>
             */
            public Builder add(java.util.Map<String, ?> add) {
                this.add = add;
                return this;
            }

            /**
             * <p>The values to remove from the header.</p>
             */
            public Builder remove(java.util.List<String> remove) {
                this.remove = remove;
                return this;
            }

            /**
             * <p>Overwrites the header specified by the key with the given value.</p>
             */
            public Builder set(java.util.Map<String, ?> set) {
                this.set = set;
                return this;
            }

            public HeadersResponse build() {
                return new HeadersResponse(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
     */
    public static class RouteDestinationsHeaders extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Request")
        private HeadersRequest request;

        @com.aliyun.core.annotation.NameInMap("Response")
        private HeadersResponse response;

        private RouteDestinationsHeaders(Builder builder) {
            this.request = builder.request;
            this.response = builder.response;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RouteDestinationsHeaders create() {
            return builder().build();
        }

        /**
         * @return request
         */
        public HeadersRequest getRequest() {
            return this.request;
        }

        /**
         * @return response
         */
        public HeadersResponse getResponse() {
            return this.response;
        }

        public static final class Builder {
            private HeadersRequest request; 
            private HeadersResponse response; 

            private Builder() {
            } 

            private Builder(RouteDestinationsHeaders model) {
                this.request = model.request;
                this.response = model.response;
            } 

            /**
             * <p>The request headers to manipulate.</p>
             */
            public Builder request(HeadersRequest request) {
                this.request = request;
                return this;
            }

            /**
             * <p>The processing to perform before a response is returned.</p>
             */
            public Builder response(HeadersResponse response) {
                this.response = response;
                return this;
            }

            public RouteDestinationsHeaders build() {
                return new RouteDestinationsHeaders(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
     */
    public static class RouteDestinations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Destination")
        private Destination destination;

        @com.aliyun.core.annotation.NameInMap("Headers")
        private RouteDestinationsHeaders headers;

        @com.aliyun.core.annotation.NameInMap("Weight")
        private Integer weight;

        private RouteDestinations(Builder builder) {
            this.destination = builder.destination;
            this.headers = builder.headers;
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
         * @return headers
         */
        public RouteDestinationsHeaders getHeaders() {
            return this.headers;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private Destination destination; 
            private RouteDestinationsHeaders headers; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(RouteDestinations model) {
                this.destination = model.destination;
                this.headers = model.headers;
                this.weight = model.weight;
            } 

            /**
             * <p>The destination that uniquely identifies the service instance to which the request or connection is forwarded.</p>
             */
            public Builder destination(Destination destination) {
                this.destination = destination;
                return this;
            }

            /**
             * <p>The request and response headers to be manipulated.</p>
             */
            public Builder headers(RouteDestinationsHeaders headers) {
                this.headers = headers;
                return this;
            }

            /**
             * <p>The traffic weight. The value ranges from 1 to 100.</p>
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
     * {@link DescribeIstioGatewayRouteDetailResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIstioGatewayRouteDetailResponseBody</p>
     */
    public static class RouteDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Domains")
        private java.util.List<String> domains;

        @com.aliyun.core.annotation.NameInMap("HTTPAdvancedOptions")
        private HTTPAdvancedOptions HTTPAdvancedOptions;

        @com.aliyun.core.annotation.NameInMap("HasUnsafeFeatures")
        private Boolean hasUnsafeFeatures;

        @com.aliyun.core.annotation.NameInMap("MatchRequest")
        private MatchRequest matchRequest;

        @com.aliyun.core.annotation.NameInMap("RawVSRoute")
        private String rawVSRoute;

        @com.aliyun.core.annotation.NameInMap("RouteDestinations")
        private java.util.List<RouteDestinations> routeDestinations;

        @com.aliyun.core.annotation.NameInMap("RouteName")
        private String routeName;

        @com.aliyun.core.annotation.NameInMap("RouteType")
        private String routeType;

        private RouteDetail(Builder builder) {
            this.domains = builder.domains;
            this.HTTPAdvancedOptions = builder.HTTPAdvancedOptions;
            this.hasUnsafeFeatures = builder.hasUnsafeFeatures;
            this.matchRequest = builder.matchRequest;
            this.rawVSRoute = builder.rawVSRoute;
            this.routeDestinations = builder.routeDestinations;
            this.routeName = builder.routeName;
            this.routeType = builder.routeType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RouteDetail create() {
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
         * @return hasUnsafeFeatures
         */
        public Boolean getHasUnsafeFeatures() {
            return this.hasUnsafeFeatures;
        }

        /**
         * @return matchRequest
         */
        public MatchRequest getMatchRequest() {
            return this.matchRequest;
        }

        /**
         * @return rawVSRoute
         */
        public String getRawVSRoute() {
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
            private Boolean hasUnsafeFeatures; 
            private MatchRequest matchRequest; 
            private String rawVSRoute; 
            private java.util.List<RouteDestinations> routeDestinations; 
            private String routeName; 
            private String routeType; 

            private Builder() {
            } 

            private Builder(RouteDetail model) {
                this.domains = model.domains;
                this.HTTPAdvancedOptions = model.HTTPAdvancedOptions;
                this.hasUnsafeFeatures = model.hasUnsafeFeatures;
                this.matchRequest = model.matchRequest;
                this.rawVSRoute = model.rawVSRoute;
                this.routeDestinations = model.routeDestinations;
                this.routeName = model.routeName;
                this.routeType = model.routeType;
            } 

            /**
             * <p>The list of domain names to match.</p>
             */
            public Builder domains(java.util.List<String> domains) {
                this.domains = domains;
                return this;
            }

            /**
             * <p>The advanced configuration options for HTTP routing.</p>
             */
            public Builder HTTPAdvancedOptions(HTTPAdvancedOptions HTTPAdvancedOptions) {
                this.HTTPAdvancedOptions = HTTPAdvancedOptions;
                return this;
            }

            /**
             * <p>If this parameter is set to `true`, the raw YAML contains features that are not supported by the current interface.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasUnsafeFeatures(Boolean hasUnsafeFeatures) {
                this.hasUnsafeFeatures = hasUnsafeFeatures;
                return this;
            }

            /**
             * <p>The route matching rules.</p>
             */
            public Builder matchRequest(MatchRequest matchRequest) {
                this.matchRequest = matchRequest;
                return this;
            }

            /**
             * <p>The raw YAML of the VirtualService, serialized as a JSON string.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder rawVSRoute(String rawVSRoute) {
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
             * <p>The name of the routing rule.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-route</p>
             */
            public Builder routeName(String routeName) {
                this.routeName = routeName;
                return this;
            }

            /**
             * <p>The type of the routing rule. Valid values: <code>HTTP</code>, <code>TLS</code>, and <code>TCP</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder routeType(String routeType) {
                this.routeType = routeType;
                return this;
            }

            public RouteDetail build() {
                return new RouteDetail(this);
            } 

        } 

    }
}
