// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mhub20170825.models;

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
 * {@link DescribeDashboardRequest} extends {@link RequestModel}
 *
 * <p>DescribeDashboardRequest</p>
 */
public class DescribeDashboardRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppKey")
    private String appKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppType")
    private Integer appType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppVersion")
    private String appVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Keyword")
    private String keyword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProxyAction")
    private String proxyAction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceName")
    private String serviceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    private DescribeDashboardRequest(Builder builder) {
        super(builder);
        this.appKey = builder.appKey;
        this.appType = builder.appType;
        this.appVersion = builder.appVersion;
        this.endTime = builder.endTime;
        this.keyword = builder.keyword;
        this.proxyAction = builder.proxyAction;
        this.serviceName = builder.serviceName;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDashboardRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appKey
     */
    public String getAppKey() {
        return this.appKey;
    }

    /**
     * @return appType
     */
    public Integer getAppType() {
        return this.appType;
    }

    /**
     * @return appVersion
     */
    public String getAppVersion() {
        return this.appVersion;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return keyword
     */
    public String getKeyword() {
        return this.keyword;
    }

    /**
     * @return proxyAction
     */
    public String getProxyAction() {
        return this.proxyAction;
    }

    /**
     * @return serviceName
     */
    public String getServiceName() {
        return this.serviceName;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    public static final class Builder extends Request.Builder<DescribeDashboardRequest, Builder> {
        private String appKey; 
        private Integer appType; 
        private String appVersion; 
        private Long endTime; 
        private String keyword; 
        private String proxyAction; 
        private String serviceName; 
        private Long startTime; 

        private Builder() {
            super();
        } 

        private Builder(DescribeDashboardRequest request) {
            super(request);
            this.appKey = request.appKey;
            this.appType = request.appType;
            this.appVersion = request.appVersion;
            this.endTime = request.endTime;
            this.keyword = request.keyword;
            this.proxyAction = request.proxyAction;
            this.serviceName = request.serviceName;
            this.startTime = request.startTime;
        } 

        /**
         * <p>The AppKey of the application, which uniquely identifies the application.</p>
         * 
         * <strong>example:</strong>
         * <p>29201799</p>
         */
        public Builder appKey(String appKey) {
            this.putQueryParameter("AppKey", appKey);
            this.appKey = appKey;
            return this;
        }

        /**
         * <p>The application type. Valid values:</p>
         * <ul>
         * <li>1: iOS.</li>
         * <li>2: Android.</li>
         * <li>8: Mobi web client.</li>
         * <li>9: Mobi mobile client.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder appType(Integer appType) {
            this.putQueryParameter("AppType", appType);
            this.appType = appType;
            return this;
        }

        /**
         * <p>The application version. Default value: the latest version.</p>
         * 
         * <strong>example:</strong>
         * <p>4.8</p>
         */
        public Builder appVersion(String appVersion) {
            this.putQueryParameter("AppVersion", appVersion);
            this.appVersion = appVersion;
            return this;
        }

        /**
         * <p>The end time of the query. The value is a UNIX timestamp accurate to milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1681985390256</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>An unused field.</p>
         * 
         * <strong>example:</strong>
         * <p>deprecated</p>
         */
        public Builder keyword(String keyword) {
            this.putQueryParameter("Keyword", keyword);
            this.keyword = keyword;
            return this;
        }

        /**
         * <p>The sub-query action. This parameter takes effect only when ServiceName is set to apm. Valid sub-queries: query application versions, query performance monitoring overview, and query crash overview.</p>
         * 
         * <strong>example:</strong>
         * <p>queryAppVersions</p>
         */
        public Builder proxyAction(String proxyAction) {
            this.putQueryParameter("ProxyAction", proxyAction);
            this.proxyAction = proxyAction;
            return this;
        }

        /**
         * <p>The product name.</p>
         * 
         * <strong>example:</strong>
         * <p>mqc</p>
         */
        public Builder serviceName(String serviceName) {
            this.putQueryParameter("ServiceName", serviceName);
            this.serviceName = serviceName;
            return this;
        }

        /**
         * <p>The start time of the query. The value is a UNIX timestamp accurate to milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1681369984564</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        @Override
        public DescribeDashboardRequest build() {
            return new DescribeDashboardRequest(this);
        } 

    } 

}
