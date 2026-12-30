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
 * {@link UpdatePrivateAccessApplicationL7SwitchRequest} extends {@link RequestModel}
 *
 * <p>UpdatePrivateAccessApplicationL7SwitchRequest</p>
 */
public class UpdatePrivateAccessApplicationL7SwitchRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ApplicationId")
    private String applicationId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DevTagMarkStatus")
    private String devTagMarkStatus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DownloadAuditStatus")
    private String downloadAuditStatus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PortRanges")
    private java.util.List<PortRanges> portRanges;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SrcIpMarkStatus")
    private String srcIpMarkStatus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TimeoutSec")
    private Integer timeoutSec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UrlAccessMode")
    private String urlAccessMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UrlAccessPaths")
    private java.util.List<UrlAccessPaths> urlAccessPaths;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UrlAccessPathsV2")
    private java.util.List<UrlAccessPathsV2> urlAccessPathsV2;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UserMarkStatus")
    private String userMarkStatus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ZeroTrustStatus")
    private String zeroTrustStatus;

    private UpdatePrivateAccessApplicationL7SwitchRequest(Builder builder) {
        super(builder);
        this.applicationId = builder.applicationId;
        this.devTagMarkStatus = builder.devTagMarkStatus;
        this.downloadAuditStatus = builder.downloadAuditStatus;
        this.portRanges = builder.portRanges;
        this.srcIpMarkStatus = builder.srcIpMarkStatus;
        this.status = builder.status;
        this.timeoutSec = builder.timeoutSec;
        this.urlAccessMode = builder.urlAccessMode;
        this.urlAccessPaths = builder.urlAccessPaths;
        this.urlAccessPathsV2 = builder.urlAccessPathsV2;
        this.userMarkStatus = builder.userMarkStatus;
        this.zeroTrustStatus = builder.zeroTrustStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdatePrivateAccessApplicationL7SwitchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return urlAccessPaths
     */
    public java.util.List<UrlAccessPaths> getUrlAccessPaths() {
        return this.urlAccessPaths;
    }

    /**
     * @return urlAccessPathsV2
     */
    public java.util.List<UrlAccessPathsV2> getUrlAccessPathsV2() {
        return this.urlAccessPathsV2;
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

    public static final class Builder extends Request.Builder<UpdatePrivateAccessApplicationL7SwitchRequest, Builder> {
        private String applicationId; 
        private String devTagMarkStatus; 
        private String downloadAuditStatus; 
        private java.util.List<PortRanges> portRanges; 
        private String srcIpMarkStatus; 
        private String status; 
        private Integer timeoutSec; 
        private String urlAccessMode; 
        private java.util.List<UrlAccessPaths> urlAccessPaths; 
        private java.util.List<UrlAccessPathsV2> urlAccessPathsV2; 
        private String userMarkStatus; 
        private String zeroTrustStatus; 

        private Builder() {
            super();
        } 

        private Builder(UpdatePrivateAccessApplicationL7SwitchRequest request) {
            super(request);
            this.applicationId = request.applicationId;
            this.devTagMarkStatus = request.devTagMarkStatus;
            this.downloadAuditStatus = request.downloadAuditStatus;
            this.portRanges = request.portRanges;
            this.srcIpMarkStatus = request.srcIpMarkStatus;
            this.status = request.status;
            this.timeoutSec = request.timeoutSec;
            this.urlAccessMode = request.urlAccessMode;
            this.urlAccessPaths = request.urlAccessPaths;
            this.urlAccessPathsV2 = request.urlAccessPathsV2;
            this.userMarkStatus = request.userMarkStatus;
            this.zeroTrustStatus = request.zeroTrustStatus;
        } 

        /**
         * <p>The ID of the internal access application. Required.</p>
         * 
         * <strong>example:</strong>
         * <p>pa-application-e12860ef6c48****</p>
         */
        public Builder applicationId(String applicationId) {
            this.putBodyParameter("ApplicationId", applicationId);
            this.applicationId = applicationId;
            return this;
        }

        /**
         * <p>The device tag marking switch. Required. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        public Builder devTagMarkStatus(String devTagMarkStatus) {
            this.putBodyParameter("DevTagMarkStatus", devTagMarkStatus);
            this.devTagMarkStatus = devTagMarkStatus;
            return this;
        }

        /**
         * <p>The download audit switch for sensitive applications. Optional. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        public Builder downloadAuditStatus(String downloadAuditStatus) {
            this.putBodyParameter("DownloadAuditStatus", downloadAuditStatus);
            this.downloadAuditStatus = downloadAuditStatus;
            return this;
        }

        /**
         * <p>The port ranges for the internal access application. Multiple port ranges must not be duplicated or overlap. You can specify up to 50 port ranges. This parameter takes effect and is verified only when Status is set to <strong>Enabled</strong>. If this parameter is not specified or an empty set is specified when Status is set to <strong>Enabled</strong>, the default ports 80, 443, 8080, and 465 are used. The effective ports are the intersection of the ports specified in this request and the configured port ranges of the internal access application.</p>
         */
        public Builder portRanges(java.util.List<PortRanges> portRanges) {
            this.putBodyParameter("PortRanges", portRanges);
            this.portRanges = portRanges;
            return this;
        }

        /**
         * <p>The source IP marking switch. Required. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        public Builder srcIpMarkStatus(String srcIpMarkStatus) {
            this.putBodyParameter("SrcIpMarkStatus", srcIpMarkStatus);
            this.srcIpMarkStatus = srcIpMarkStatus;
            return this;
        }

        /**
         * <p>The master switch for the Layer 7 access switch of the internal access application. Required. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * <p>When this parameter is set to <strong>Disabled</strong>, PortRanges is neither verified nor saved.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        public Builder status(String status) {
            this.putBodyParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The request timeout period in seconds. Valid values: 1 to 3600. Default value: 60. If this parameter is not specified or an invalid value is specified, the default value 60 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder timeoutSec(Integer timeoutSec) {
            this.putBodyParameter("TimeoutSec", timeoutSec);
            this.timeoutSec = timeoutSec;
            return this;
        }

        /**
         * <p>The URL list type of the application, which takes effect for all rule groups. Allow indicates a whitelist, which allows only requests that match any rule group. Block indicates a blacklist, which blocks only requests that match any rule group. If no valid rules exist, access is not restricted. If this parameter is not specified, the original list type is retained. For the first configuration, the default value is Allow.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        public Builder urlAccessMode(String urlAccessMode) {
            this.putBodyParameter("UrlAccessMode", urlAccessMode);
            this.urlAccessMode = urlAccessMode;
            return this;
        }

        /**
         * <p>The URL access whitelist rules for the application. You can specify up to 20 rule groups. The size of the JSON-serialized string cannot exceed 2,048 bytes. This parameter takes effect only when Status is set to Enabled. A request passes the URL check only when both the path and the method match any rule group. Otherwise, the request is blocked. Requests that are already blocked by access policies are not allowed even if they pass the URL check. If this parameter is not specified or an empty array is specified, the original rules are cleared. The rules are also cleared when Status is set to Disabled.</p>
         */
        public Builder urlAccessPaths(java.util.List<UrlAccessPaths> urlAccessPaths) {
            this.putBodyParameter("UrlAccessPaths", urlAccessPaths);
            this.urlAccessPaths = urlAccessPaths;
            return this;
        }

        /**
         * <p>The list of URL access rule groups for the application, committed as a JSON array. You can specify up to 20 groups. This parameter takes effect only when application access hardening is enabled. A request matches a rule group only when both the request path and the request method meet the conditions of the same group. Do not specify this parameter and UrlAccessPaths at the same time. If you specify an empty array, omit both path parameters, or disable application access hardening, the original rules are cleared.</p>
         */
        public Builder urlAccessPathsV2(java.util.List<UrlAccessPathsV2> urlAccessPathsV2) {
            String urlAccessPathsV2Shrink = shrink(urlAccessPathsV2, "UrlAccessPathsV2", "json");
            this.putBodyParameter("UrlAccessPathsV2", urlAccessPathsV2Shrink);
            this.urlAccessPathsV2 = urlAccessPathsV2;
            return this;
        }

        /**
         * <p>The user marking switch. Required. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        public Builder userMarkStatus(String userMarkStatus) {
            this.putBodyParameter("UserMarkStatus", userMarkStatus);
            this.userMarkStatus = userMarkStatus;
            return this;
        }

        /**
         * <p>The host anti-bypass switch. Required. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        public Builder zeroTrustStatus(String zeroTrustStatus) {
            this.putBodyParameter("ZeroTrustStatus", zeroTrustStatus);
            this.zeroTrustStatus = zeroTrustStatus;
            return this;
        }

        @Override
        public UpdatePrivateAccessApplicationL7SwitchRequest build() {
            return new UpdatePrivateAccessApplicationL7SwitchRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdatePrivateAccessApplicationL7SwitchRequest} extends {@link TeaModel}
     *
     * <p>UpdatePrivateAccessApplicationL7SwitchRequest</p>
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
             * <p>The start port. The value must be less than or equal to the end port.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder begin(Integer begin) {
                this.begin = begin;
                return this;
            }

            /**
             * <p>The end port. The value must be greater than or equal to the start port.</p>
             * 
             * <strong>example:</strong>
             * <p>81</p>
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
     * {@link UpdatePrivateAccessApplicationL7SwitchRequest} extends {@link TeaModel}
     *
     * <p>UpdatePrivateAccessApplicationL7SwitchRequest</p>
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
             * <p>The list of HTTP request methods allowed for the paths in this group. You can specify up to 7 methods. If this parameter is not specified or an empty array is specified, the request methods are not restricted.</p>
             */
            public Builder allowMethods(java.util.List<String> allowMethods) {
                this.allowMethods = allowMethods;
                return this;
            }

            /**
             * <p>The list of URL paths allowed for access in this group. You must specify at least 1 path and up to 20 paths. The paths match the path part of the request, excluding the protocol, domain name, and query parameters.</p>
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
     * {@link UpdatePrivateAccessApplicationL7SwitchRequest} extends {@link TeaModel}
     *
     * <p>UpdatePrivateAccessApplicationL7SwitchRequest</p>
     */
    public static class UrlAccessPathsV2 extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowMethods")
        private java.util.List<String> allowMethods;

        @com.aliyun.core.annotation.NameInMap("Urls")
        private java.util.List<String> urls;

        private UrlAccessPathsV2(Builder builder) {
            this.allowMethods = builder.allowMethods;
            this.urls = builder.urls;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UrlAccessPathsV2 create() {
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

            private Builder(UrlAccessPathsV2 model) {
                this.allowMethods = model.allowMethods;
                this.urls = model.urls;
            } 

            /**
             * <p>The list of HTTP request methods to match in this group. A whitelist allows only matched requests, and a blacklist blocks matched requests. If only paths are specified, all request methods are matched. If both paths and request methods are empty, this group is ignored.</p>
             */
            public Builder allowMethods(java.util.List<String> allowMethods) {
                this.allowMethods = allowMethods;
                return this;
            }

            /**
             * <p>The list of URL paths in this group. The number of paths in each group cannot exceed the value of UrlAccessPathLimit, and you can specify up to 20 wildcard paths. If only request methods are specified, all paths are matched.</p>
             */
            public Builder urls(java.util.List<String> urls) {
                this.urls = urls;
                return this;
            }

            public UrlAccessPathsV2 build() {
                return new UrlAccessPathsV2(this);
            } 

        } 

    }
}
