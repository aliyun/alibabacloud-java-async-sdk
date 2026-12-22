// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link UpdateDnsGtmMonitorRequest} extends {@link RequestModel}
 *
 * <p>UpdateDnsGtmMonitorRequest</p>
 */
public class UpdateDnsGtmMonitorRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EvaluationCount")
    @com.aliyun.core.annotation.Validation(maximum = 3, minimum = 1)
    private Integer evaluationCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Interval")
    @com.aliyun.core.annotation.Validation(maximum = 60, minimum = 15)
    private Integer interval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IspCityNode")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<IspCityNode> ispCityNode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MonitorConfigId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String monitorConfigId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MonitorExtendInfo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String monitorExtendInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProtocolType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String protocolType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Timeout")
    @com.aliyun.core.annotation.Validation(maximum = 10000, minimum = 1000)
    private Integer timeout;

    private UpdateDnsGtmMonitorRequest(Builder builder) {
        super(builder);
        this.evaluationCount = builder.evaluationCount;
        this.interval = builder.interval;
        this.ispCityNode = builder.ispCityNode;
        this.lang = builder.lang;
        this.monitorConfigId = builder.monitorConfigId;
        this.monitorExtendInfo = builder.monitorExtendInfo;
        this.protocolType = builder.protocolType;
        this.timeout = builder.timeout;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDnsGtmMonitorRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return evaluationCount
     */
    public Integer getEvaluationCount() {
        return this.evaluationCount;
    }

    /**
     * @return interval
     */
    public Integer getInterval() {
        return this.interval;
    }

    /**
     * @return ispCityNode
     */
    public java.util.List<IspCityNode> getIspCityNode() {
        return this.ispCityNode;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return monitorConfigId
     */
    public String getMonitorConfigId() {
        return this.monitorConfigId;
    }

    /**
     * @return monitorExtendInfo
     */
    public String getMonitorExtendInfo() {
        return this.monitorExtendInfo;
    }

    /**
     * @return protocolType
     */
    public String getProtocolType() {
        return this.protocolType;
    }

    /**
     * @return timeout
     */
    public Integer getTimeout() {
        return this.timeout;
    }

    public static final class Builder extends Request.Builder<UpdateDnsGtmMonitorRequest, Builder> {
        private Integer evaluationCount; 
        private Integer interval; 
        private java.util.List<IspCityNode> ispCityNode; 
        private String lang; 
        private String monitorConfigId; 
        private String monitorExtendInfo; 
        private String protocolType; 
        private Integer timeout; 

        private Builder() {
            super();
        } 

        private Builder(UpdateDnsGtmMonitorRequest request) {
            super(request);
            this.evaluationCount = request.evaluationCount;
            this.interval = request.interval;
            this.ispCityNode = request.ispCityNode;
            this.lang = request.lang;
            this.monitorConfigId = request.monitorConfigId;
            this.monitorExtendInfo = request.monitorExtendInfo;
            this.protocolType = request.protocolType;
            this.timeout = request.timeout;
        } 

        /**
         * <p>The number of consecutive health checks.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder evaluationCount(Integer evaluationCount) {
            this.putQueryParameter("EvaluationCount", evaluationCount);
            this.evaluationCount = evaluationCount;
            return this;
        }

        /**
         * <p>The health check interval. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder interval(Integer interval) {
            this.putQueryParameter("Interval", interval);
            this.interval = interval;
            return this;
        }

        /**
         * <p>The list of city nodes for health checks.</p>
         * <p>This parameter is required.</p>
         */
        public Builder ispCityNode(java.util.List<IspCityNode> ispCityNode) {
            this.putQueryParameter("IspCityNode", ispCityNode);
            this.ispCityNode = ispCityNode;
            return this;
        }

        /**
         * <p>The language of the response. Default value: en. Valid values: en, zh, and ja.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The ID of the health check configuration. You can call the <a href="https://www.alibabacloud.com/help/en/dns/api-alidns-2015-01-09-describednsgtminstanceaddresspool">DescribeDnsGtmInstanceAddressPool</a> operation to obtain the ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Monito******</p>
         */
        public Builder monitorConfigId(String monitorConfigId) {
            this.putQueryParameter("MonitorConfigId", monitorConfigId);
            this.monitorConfigId = monitorConfigId;
            return this;
        }

        /**
         * <p>The extended information. The required parameters vary based on the health check protocol.</p>
         * <ul>
         * <li><p>HTTP(S):</p>
         * <ul>
         * <li><p>port: The port for the health check.</p>
         * </li>
         * <li><p>host: The Host header.</p>
         * </li>
         * <li><p>path: The URL path.</p>
         * </li>
         * <li><p>code: The health check is considered abnormal if the returned status code is greater than the specified value. For example, if you set this parameter to 400, a returned status code of 404 is considered abnormal.</p>
         * </li>
         * <li><p>failureRate: The failure rate.</p>
         * </li>
         * <li><p>sni: Specifies whether to enable Server Name Indication (SNI). This parameter is available only for the HTTPS protocol.</p>
         * <ul>
         * <li><p>true: Enable SNI.</p>
         * </li>
         * <li><p>false: Disable SNI.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>nodeType: The type of the node for health checks when the address pool type is DOMAIN.</p>
         * <ul>
         * <li><p>IPV4</p>
         * </li>
         * <li><p>IPV6</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * <li><p>PING:</p>
         * <ul>
         * <li><p>failureRate: The failure rate.</p>
         * </li>
         * <li><p>packetNum: The number of ping packets.</p>
         * </li>
         * <li><p>packetLossRate: The packet loss rate.</p>
         * </li>
         * <li><p>nodeType: The type of the node for health checks when the address pool type is DOMAIN.</p>
         * <ul>
         * <li><p>IPV4</p>
         * </li>
         * <li><p>IPV6</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * <li><p>TCP:</p>
         * <ul>
         * <li><p>port: The port for the health check.</p>
         * </li>
         * <li><p>failureRate: The failure rate.</p>
         * </li>
         * <li><p>nodeType: The type of the node for health checks when the address pool type is DOMAIN.</p>
         * <ul>
         * <li><p>IPV4</p>
         * </li>
         * <li><p>IPV6</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;code&quot;:200,&quot;path&quot;:&quot;\index.htm&quot;,&quot;host&quot;:&quot;aliyun.com&quot;}</p>
         */
        public Builder monitorExtendInfo(String monitorExtendInfo) {
            this.putQueryParameter("MonitorExtendInfo", monitorExtendInfo);
            this.monitorExtendInfo = monitorExtendInfo;
            return this;
        }

        /**
         * <p>The health check protocol. Valid values:</p>
         * <ul>
         * <li><p>HTTP</p>
         * </li>
         * <li><p>HTTPS</p>
         * </li>
         * <li><p>PING</p>
         * </li>
         * <li><p>TCP</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>http</p>
         */
        public Builder protocolType(String protocolType) {
            this.putQueryParameter("ProtocolType", protocolType);
            this.protocolType = protocolType;
            return this;
        }

        /**
         * <p>The timeout period for a health check. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3000</p>
         */
        public Builder timeout(Integer timeout) {
            this.putQueryParameter("Timeout", timeout);
            this.timeout = timeout;
            return this;
        }

        @Override
        public UpdateDnsGtmMonitorRequest build() {
            return new UpdateDnsGtmMonitorRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateDnsGtmMonitorRequest} extends {@link TeaModel}
     *
     * <p>UpdateDnsGtmMonitorRequest</p>
     */
    public static class IspCityNode extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CityCode")
        private String cityCode;

        @com.aliyun.core.annotation.NameInMap("IspCode")
        private String ispCode;

        private IspCityNode(Builder builder) {
            this.cityCode = builder.cityCode;
            this.ispCode = builder.ispCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IspCityNode create() {
            return builder().build();
        }

        /**
         * @return cityCode
         */
        public String getCityCode() {
            return this.cityCode;
        }

        /**
         * @return ispCode
         */
        public String getIspCode() {
            return this.ispCode;
        }

        public static final class Builder {
            private String cityCode; 
            private String ispCode; 

            private Builder() {
            } 

            private Builder(IspCityNode model) {
                this.cityCode = model.cityCode;
                this.ispCode = model.ispCode;
            } 

            /**
             * <p>The city code of the health check node.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder cityCode(String cityCode) {
                this.cityCode = cityCode;
                return this;
            }

            /**
             * <p>The carrier code of the health check node.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder ispCode(String ispCode) {
                this.ispCode = ispCode;
                return this;
            }

            public IspCityNode build() {
                return new IspCityNode(this);
            } 

        } 

    }
}
