// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link ListPrivateAccessApplicationL7SwitchesResponseBody} extends {@link TeaModel}
 *
 * <p>ListPrivateAccessApplicationL7SwitchesResponseBody</p>
 */
public class ListPrivateAccessApplicationL7SwitchesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("L7Switches")
    private java.util.List<L7Switches> l7Switches;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListPrivateAccessApplicationL7SwitchesResponseBody(Builder builder) {
        this.l7Switches = builder.l7Switches;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPrivateAccessApplicationL7SwitchesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return l7Switches
     */
    public java.util.List<L7Switches> getL7Switches() {
        return this.l7Switches;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<L7Switches> l7Switches; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListPrivateAccessApplicationL7SwitchesResponseBody model) {
            this.l7Switches = model.l7Switches;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The Layer 7 application configurations.</p>
         */
        public Builder l7Switches(java.util.List<L7Switches> l7Switches) {
            this.l7Switches = l7Switches;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ED459CAD-8D3F-51B8-AEA5-CAABC0325022</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListPrivateAccessApplicationL7SwitchesResponseBody build() {
            return new ListPrivateAccessApplicationL7SwitchesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListPrivateAccessApplicationL7SwitchesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPrivateAccessApplicationL7SwitchesResponseBody</p>
     */
    public static class PortRanges extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Begin")
        private Integer begin;

        @com.aliyun.core.annotation.NameInMap("End")
        private Integer end;

        private PortRanges(Builder builder) {
            this.begin = builder.begin;
            this.end = builder.end;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PortRanges create() {
            return builder().build();
        }

        /**
         * @return begin
         */
        public Integer getBegin() {
            return this.begin;
        }

        /**
         * @return end
         */
        public Integer getEnd() {
            return this.end;
        }

        public static final class Builder {
            private Integer begin; 
            private Integer end; 

            private Builder() {
            } 

            private Builder(PortRanges model) {
                this.begin = model.begin;
                this.end = model.end;
            } 

            /**
             * <p>The start port.</p>
             * 
             * <strong>example:</strong>
             * <p>2379</p>
             */
            public Builder begin(Integer begin) {
                this.begin = begin;
                return this;
            }

            /**
             * <p>The end port. The value must be greater than or equal to the start port.</p>
             * 
             * <strong>example:</strong>
             * <p>24</p>
             */
            public Builder end(Integer end) {
                this.end = end;
                return this;
            }

            public PortRanges build() {
                return new PortRanges(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPrivateAccessApplicationL7SwitchesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPrivateAccessApplicationL7SwitchesResponseBody</p>
     */
    public static class UrlAccessPaths extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowMethods")
        private java.util.List<String> allowMethods;

        @com.aliyun.core.annotation.NameInMap("Urls")
        private java.util.List<String> urls;

        private UrlAccessPaths(Builder builder) {
            this.allowMethods = builder.allowMethods;
            this.urls = builder.urls;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UrlAccessPaths create() {
            return builder().build();
        }

        /**
         * @return allowMethods
         */
        public java.util.List<String> getAllowMethods() {
            return this.allowMethods;
        }

        /**
         * @return urls
         */
        public java.util.List<String> getUrls() {
            return this.urls;
        }

        public static final class Builder {
            private java.util.List<String> allowMethods; 
            private java.util.List<String> urls; 

            private Builder() {
            } 

            private Builder(UrlAccessPaths model) {
                this.allowMethods = model.allowMethods;
                this.urls = model.urls;
            } 

            /**
             * <p>The list of HTTP request methods allowed for the paths in this group. An empty value indicates that request methods are not restricted.</p>
             */
            public Builder allowMethods(java.util.List<String> allowMethods) {
                this.allowMethods = allowMethods;
                return this;
            }

            /**
             * <p>The list of URL paths allowed for access in this group. The list must contain at least 1 path and at most 20 paths. The paths match the path part in the request, excluding the protocol, domain name, and query parameters.</p>
             */
            public Builder urls(java.util.List<String> urls) {
                this.urls = urls;
                return this;
            }

            public UrlAccessPaths build() {
                return new UrlAccessPaths(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPrivateAccessApplicationL7SwitchesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPrivateAccessApplicationL7SwitchesResponseBody</p>
     */
    public static class L7Switches extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplicationId")
        private String applicationId;

        @com.aliyun.core.annotation.NameInMap("DevTagMarkStatus")
        private String devTagMarkStatus;

        @com.aliyun.core.annotation.NameInMap("DownloadAuditStatus")
        private String downloadAuditStatus;

        @com.aliyun.core.annotation.NameInMap("PortRanges")
        private java.util.List<PortRanges> portRanges;

        @com.aliyun.core.annotation.NameInMap("SrcIpMarkStatus")
        private String srcIpMarkStatus;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TimeoutSec")
        private Integer timeoutSec;

        @com.aliyun.core.annotation.NameInMap("UrlAccessMode")
        private String urlAccessMode;

        @com.aliyun.core.annotation.NameInMap("UrlAccessPathLimit")
        private Long urlAccessPathLimit;

        @com.aliyun.core.annotation.NameInMap("UrlAccessPaths")
        private java.util.List<UrlAccessPaths> urlAccessPaths;

        @com.aliyun.core.annotation.NameInMap("UserMarkStatus")
        private String userMarkStatus;

        @com.aliyun.core.annotation.NameInMap("ZeroTrustStatus")
        private String zeroTrustStatus;

        private L7Switches(Builder builder) {
            this.applicationId = builder.applicationId;
            this.devTagMarkStatus = builder.devTagMarkStatus;
            this.downloadAuditStatus = builder.downloadAuditStatus;
            this.portRanges = builder.portRanges;
            this.srcIpMarkStatus = builder.srcIpMarkStatus;
            this.status = builder.status;
            this.timeoutSec = builder.timeoutSec;
            this.urlAccessMode = builder.urlAccessMode;
            this.urlAccessPathLimit = builder.urlAccessPathLimit;
            this.urlAccessPaths = builder.urlAccessPaths;
            this.userMarkStatus = builder.userMarkStatus;
            this.zeroTrustStatus = builder.zeroTrustStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static L7Switches create() {
            return builder().build();
        }

        /**
         * @return applicationId
         */
        public String getApplicationId() {
            return this.applicationId;
        }

        /**
         * @return devTagMarkStatus
         */
        public String getDevTagMarkStatus() {
            return this.devTagMarkStatus;
        }

        /**
         * @return downloadAuditStatus
         */
        public String getDownloadAuditStatus() {
            return this.downloadAuditStatus;
        }

        /**
         * @return portRanges
         */
        public java.util.List<PortRanges> getPortRanges() {
            return this.portRanges;
        }

        /**
         * @return srcIpMarkStatus
         */
        public String getSrcIpMarkStatus() {
            return this.srcIpMarkStatus;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return timeoutSec
         */
        public Integer getTimeoutSec() {
            return this.timeoutSec;
        }

        /**
         * @return urlAccessMode
         */
        public String getUrlAccessMode() {
            return this.urlAccessMode;
        }

        /**
         * @return urlAccessPathLimit
         */
        public Long getUrlAccessPathLimit() {
            return this.urlAccessPathLimit;
        }

        /**
         * @return urlAccessPaths
         */
        public java.util.List<UrlAccessPaths> getUrlAccessPaths() {
            return this.urlAccessPaths;
        }

        /**
         * @return userMarkStatus
         */
        public String getUserMarkStatus() {
            return this.userMarkStatus;
        }

        /**
         * @return zeroTrustStatus
         */
        public String getZeroTrustStatus() {
            return this.zeroTrustStatus;
        }

        public static final class Builder {
            private String applicationId; 
            private String devTagMarkStatus; 
            private String downloadAuditStatus; 
            private java.util.List<PortRanges> portRanges; 
            private String srcIpMarkStatus; 
            private String status; 
            private Integer timeoutSec; 
            private String urlAccessMode; 
            private Long urlAccessPathLimit; 
            private java.util.List<UrlAccessPaths> urlAccessPaths; 
            private String userMarkStatus; 
            private String zeroTrustStatus; 

            private Builder() {
            } 

            private Builder(L7Switches model) {
                this.applicationId = model.applicationId;
                this.devTagMarkStatus = model.devTagMarkStatus;
                this.downloadAuditStatus = model.downloadAuditStatus;
                this.portRanges = model.portRanges;
                this.srcIpMarkStatus = model.srcIpMarkStatus;
                this.status = model.status;
                this.timeoutSec = model.timeoutSec;
                this.urlAccessMode = model.urlAccessMode;
                this.urlAccessPathLimit = model.urlAccessPathLimit;
                this.urlAccessPaths = model.urlAccessPaths;
                this.userMarkStatus = model.userMarkStatus;
                this.zeroTrustStatus = model.zeroTrustStatus;
            } 

            /**
             * <p>The ID of the internal access application.</p>
             * 
             * <strong>example:</strong>
             * <p>pa-application-bbbc550d7c6e4db6</p>
             */
            public Builder applicationId(String applicationId) {
                this.applicationId = applicationId;
                return this;
            }

            /**
             * <p>The device tag marking switch. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder devTagMarkStatus(String devTagMarkStatus) {
                this.devTagMarkStatus = devTagMarkStatus;
                return this;
            }

            /**
             * <p>The download audit switch for sensitive applications. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder downloadAuditStatus(String downloadAuditStatus) {
                this.downloadAuditStatus = downloadAuditStatus;
                return this;
            }

            /**
             * <p>The end port.</p>
             */
            public Builder portRanges(java.util.List<PortRanges> portRanges) {
                this.portRanges = portRanges;
                return this;
            }

            /**
             * <p>The source IP marking switch. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.**</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder srcIpMarkStatus(String srcIpMarkStatus) {
                this.srcIpMarkStatus = srcIpMarkStatus;
                return this;
            }

            /**
             * <p>The status of the internal access policy. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The request timeout period.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder timeoutSec(Integer timeoutSec) {
                this.timeoutSec = timeoutSec;
                return this;
            }

            /**
             * <p>The URL list type of the application. Allow indicates a whitelist, which allows only requests that match any rule group. Block indicates a blacklist, which blocks only requests that match any rule group. Access is not restricted when no valid rules exist.</p>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder urlAccessMode(String urlAccessMode) {
                this.urlAccessMode = urlAccessMode;
                return this;
            }

            /**
             * <p>The maximum number of paths that the current tenant can configure in each URL rule group. Default value: 20. Exact paths and wildcard paths are counted together. A value of 0 indicates that only request methods can be configured.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder urlAccessPathLimit(Long urlAccessPathLimit) {
                this.urlAccessPathLimit = urlAccessPathLimit;
                return this;
            }

            /**
             * <p>The URL access whitelist rules of the application. These rules take effect only when Status is set to Enabled. An empty value indicates that URLs and request methods are not restricted. A request passes the URL check only when the request path and the method simultaneously meet any rule group. Otherwise, the request is blocked. Passing the URL check does not allow requests that have already been blocked by the access policy.</p>
             */
            public Builder urlAccessPaths(java.util.List<UrlAccessPaths> urlAccessPaths) {
                this.urlAccessPaths = urlAccessPaths;
                return this;
            }

            /**
             * <p>The user marking switch. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder userMarkStatus(String userMarkStatus) {
                this.userMarkStatus = userMarkStatus;
                return this;
            }

            /**
             * <p>The host anti-bypass switch. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder zeroTrustStatus(String zeroTrustStatus) {
                this.zeroTrustStatus = zeroTrustStatus;
                return this;
            }

            public L7Switches build() {
                return new L7Switches(this);
            } 

        } 

    }
}
