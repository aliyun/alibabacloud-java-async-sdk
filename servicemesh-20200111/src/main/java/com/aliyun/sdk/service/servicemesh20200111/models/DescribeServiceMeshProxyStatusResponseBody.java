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
 * {@link DescribeServiceMeshProxyStatusResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeServiceMeshProxyStatusResponseBody</p>
 */
public class DescribeServiceMeshProxyStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("ProxyStatus")
    private java.util.List<ProxyStatus> proxyStatus;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private String success;

    private DescribeServiceMeshProxyStatusResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.proxyStatus = builder.proxyStatus;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeServiceMeshProxyStatusResponseBody create() {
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
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return proxyStatus
     */
    public java.util.List<ProxyStatus> getProxyStatus() {
        return this.proxyStatus;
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
    public String getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private java.util.List<ProxyStatus> proxyStatus; 
        private String requestId; 
        private String success; 

        private Builder() {
        } 

        private Builder(DescribeServiceMeshProxyStatusResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.proxyStatus = model.proxyStatus;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code. Valid values:</p>
         * <p>-<code> 200</code>: The status of the Istio proxy was queried.</p>
         * <ul>
         * <li><p><code>403</code>: Permission denied.</p>
         * </li>
         * <li><p><code>503</code>: A backend service error occurred.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>A list of proxy statuses.</p>
         */
        public Builder proxyStatus(java.util.List<ProxyStatus> proxyStatus) {
            this.proxyStatus = proxyStatus;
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

        /**
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder success(String success) {
            this.success = success;
            return this;
        }

        public DescribeServiceMeshProxyStatusResponseBody build() {
            return new DescribeServiceMeshProxyStatusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeServiceMeshProxyStatusResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeServiceMeshProxyStatusResponseBody</p>
     */
    public static class ProxyStatus extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClusterSynced")
        private String clusterSynced;

        @com.aliyun.core.annotation.NameInMap("EndpointPercent")
        private String endpointPercent;

        @com.aliyun.core.annotation.NameInMap("EndpointSynced")
        private String endpointSynced;

        @com.aliyun.core.annotation.NameInMap("IstioVersion")
        private String istioVersion;

        @com.aliyun.core.annotation.NameInMap("ListenerSynced")
        private String listenerSynced;

        @com.aliyun.core.annotation.NameInMap("ProxyId")
        private String proxyId;

        @com.aliyun.core.annotation.NameInMap("ProxyVersion")
        private String proxyVersion;

        @com.aliyun.core.annotation.NameInMap("RouteSynced")
        private String routeSynced;

        private ProxyStatus(Builder builder) {
            this.clusterSynced = builder.clusterSynced;
            this.endpointPercent = builder.endpointPercent;
            this.endpointSynced = builder.endpointSynced;
            this.istioVersion = builder.istioVersion;
            this.listenerSynced = builder.listenerSynced;
            this.proxyId = builder.proxyId;
            this.proxyVersion = builder.proxyVersion;
            this.routeSynced = builder.routeSynced;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProxyStatus create() {
            return builder().build();
        }

        /**
         * @return clusterSynced
         */
        public String getClusterSynced() {
            return this.clusterSynced;
        }

        /**
         * @return endpointPercent
         */
        public String getEndpointPercent() {
            return this.endpointPercent;
        }

        /**
         * @return endpointSynced
         */
        public String getEndpointSynced() {
            return this.endpointSynced;
        }

        /**
         * @return istioVersion
         */
        public String getIstioVersion() {
            return this.istioVersion;
        }

        /**
         * @return listenerSynced
         */
        public String getListenerSynced() {
            return this.listenerSynced;
        }

        /**
         * @return proxyId
         */
        public String getProxyId() {
            return this.proxyId;
        }

        /**
         * @return proxyVersion
         */
        public String getProxyVersion() {
            return this.proxyVersion;
        }

        /**
         * @return routeSynced
         */
        public String getRouteSynced() {
            return this.routeSynced;
        }

        public static final class Builder {
            private String clusterSynced; 
            private String endpointPercent; 
            private String endpointSynced; 
            private String istioVersion; 
            private String listenerSynced; 
            private String proxyId; 
            private String proxyVersion; 
            private String routeSynced; 

            private Builder() {
            } 

            private Builder(ProxyStatus model) {
                this.clusterSynced = model.clusterSynced;
                this.endpointPercent = model.endpointPercent;
                this.endpointSynced = model.endpointSynced;
                this.istioVersion = model.istioVersion;
                this.listenerSynced = model.listenerSynced;
                this.proxyId = model.proxyId;
                this.proxyVersion = model.proxyVersion;
                this.routeSynced = model.routeSynced;
            } 

            /**
             * <p>The status of the proxy. Valid values:</p>
             * <ul>
             * <li><p><code>SYNCED</code>: The proxy status is synchronized.</p>
             * </li>
             * <li><p><code>NOT SENT</code>: The proxy status is not synchronized.</p>
             * </li>
             * <li><p><code>STALE (Never Acknowledged)</code>: Istiod sent a proxy status update to Envoy, but an acknowledgment was never received.</p>
             * </li>
             * <li><p><code>STALE</code>: Istiod sent a proxy status update to Envoy, but an acknowledgment has not been received.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SYNCED</p>
             */
            public Builder clusterSynced(String clusterSynced) {
                this.clusterSynced = clusterSynced;
                return this;
            }

            /**
             * <p>The percentage of endpoints.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder endpointPercent(String endpointPercent) {
                this.endpointPercent = endpointPercent;
                return this;
            }

            /**
             * <p>The synchronization status of the endpoint. Valid values:</p>
             * <ul>
             * <li><p><code>SYNCED</code>: The endpoint status is synchronized.</p>
             * </li>
             * <li><p><code>NOT SENT</code>: The endpoint status is not synchronized.</p>
             * </li>
             * <li><p><code>STALE (Never Acknowledged)</code>: Istiod sent an endpoint status update to Envoy, but an acknowledgment was never received.</p>
             * </li>
             * <li><p><code>STALE</code>: Istiod sent an endpoint status update to Envoy, but an acknowledgment has not been received.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SYNCED</p>
             */
            public Builder endpointSynced(String endpointSynced) {
                this.endpointSynced = endpointSynced;
                return this;
            }

            /**
             * <p>The version of Istiod.</p>
             * 
             * <strong>example:</strong>
             * <p>1.9.7</p>
             */
            public Builder istioVersion(String istioVersion) {
                this.istioVersion = istioVersion;
                return this;
            }

            /**
             * <p>The synchronization status of the listener. Valid values:</p>
             * <ul>
             * <li><p><code>SYNCED</code>: The listener status is synchronized.</p>
             * </li>
             * <li><p><code>NOT SENT</code>: The listener status is not synchronized.</p>
             * </li>
             * <li><p><code>STALE (Never Acknowledged)</code>: Istiod sent a listener status update to Envoy, but an acknowledgment was never received.</p>
             * </li>
             * <li><p><code>STALE</code>: Istiod sent a listener status update to Envoy, but an acknowledgment has not been received.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SYNCED</p>
             */
            public Builder listenerSynced(String listenerSynced) {
                this.listenerSynced = listenerSynced;
                return this;
            }

            /**
             * <p>The ID of the proxy.</p>
             * 
             * <strong>example:</strong>
             * <p>119q****</p>
             */
            public Builder proxyId(String proxyId) {
                this.proxyId = proxyId;
                return this;
            }

            /**
             * <p>The version of the proxy.</p>
             * 
             * <strong>example:</strong>
             * <p>1.9.7</p>
             */
            public Builder proxyVersion(String proxyVersion) {
                this.proxyVersion = proxyVersion;
                return this;
            }

            /**
             * <p>The synchronization status of the route. Valid values:</p>
             * <ul>
             * <li><p><code>SYNCED</code>: The route status is synchronized.</p>
             * </li>
             * <li><p><code>NOT SENT</code>: The route status is not synchronized.</p>
             * </li>
             * <li><p><code>STALE (Never Acknowledged)</code>: Istiod sent a route status update to Envoy, but an acknowledgment was never received.</p>
             * </li>
             * <li><p><code>STALE</code>: Istiod sent a route status update to Envoy, but an acknowledgment has not been received.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SYNCED</p>
             */
            public Builder routeSynced(String routeSynced) {
                this.routeSynced = routeSynced;
                return this;
            }

            public ProxyStatus build() {
                return new ProxyStatus(this);
            } 

        } 

    }
}
