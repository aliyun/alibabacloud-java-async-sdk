// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeSasInstancesRequest} extends {@link RequestModel}
 *
 * <p>DescribeSasInstancesRequest</p>
 */
public class DescribeSasInstancesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccessMethod")
    private String accessMethod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentVersion")
    private String agentVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplicationId")
    private String applicationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CircuitSwitch")
    private Boolean circuitSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HostIdList")
    private java.util.List<String> hostIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HostName")
    private String hostName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Hostname")
    private String hostname;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ip")
    private String ip;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RaspType")
    private String raspType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SaleValidity")
    private Integer saleValidity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("State")
    private String state;

    private DescribeSasInstancesRequest(Builder builder) {
        super(builder);
        this.accessMethod = builder.accessMethod;
        this.agentVersion = builder.agentVersion;
        this.applicationId = builder.applicationId;
        this.circuitSwitch = builder.circuitSwitch;
        this.hostIdList = builder.hostIdList;
        this.hostName = builder.hostName;
        this.hostname = builder.hostname;
        this.ip = builder.ip;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.raspType = builder.raspType;
        this.saleValidity = builder.saleValidity;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessMethod
     */
    public String getAccessMethod() {
        return this.accessMethod;
    }

    /**
     * @return agentVersion
     */
    public String getAgentVersion() {
        return this.agentVersion;
    }

    /**
     * @return applicationId
     */
    public String getApplicationId() {
        return this.applicationId;
    }

    /**
     * @return circuitSwitch
     */
    public Boolean getCircuitSwitch() {
        return this.circuitSwitch;
    }

    /**
     * @return hostIdList
     */
    public java.util.List<String> getHostIdList() {
        return this.hostIdList;
    }

    /**
     * @return hostName
     */
    public String getHostName() {
        return this.hostName;
    }

    /**
     * @return hostname
     */
    public String getHostname() {
        return this.hostname;
    }

    /**
     * @return ip
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return raspType
     */
    public String getRaspType() {
        return this.raspType;
    }

    /**
     * @return saleValidity
     */
    public Integer getSaleValidity() {
        return this.saleValidity;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder extends Request.Builder<DescribeSasInstancesRequest, Builder> {
        private String accessMethod; 
        private String agentVersion; 
        private String applicationId; 
        private Boolean circuitSwitch; 
        private java.util.List<String> hostIdList; 
        private String hostName; 
        private String hostname; 
        private String ip; 
        private Long pageNumber; 
        private Long pageSize; 
        private String raspType; 
        private Integer saleValidity; 
        private String state; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSasInstancesRequest request) {
            super(request);
            this.accessMethod = request.accessMethod;
            this.agentVersion = request.agentVersion;
            this.applicationId = request.applicationId;
            this.circuitSwitch = request.circuitSwitch;
            this.hostIdList = request.hostIdList;
            this.hostName = request.hostName;
            this.hostname = request.hostname;
            this.ip = request.ip;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.raspType = request.raspType;
            this.saleValidity = request.saleValidity;
            this.state = request.state;
        } 

        /**
         * <p>The access method of the instance. Valid values:</p>
         * <ul>
         * <li>ATTACH: Automatic access.</li>
         * <li>MANUAL: Manual access.</li>
         * <li>ACK: ACK access.</li>
         * <li>SAE: SAE access.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MANUAL</p>
         */
        public Builder accessMethod(String accessMethod) {
            this.putQueryParameter("AccessMethod", accessMethod);
            this.accessMethod = accessMethod;
            return this;
        }

        /**
         * <p>The version of the RASP agent.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.1</p>
         */
        public Builder agentVersion(String agentVersion) {
            this.putQueryParameter("AgentVersion", agentVersion);
            this.agentVersion = agentVersion;
            return this;
        }

        /**
         * <p>The application ID.</p>
         * 
         * <strong>example:</strong>
         * <p>67e283ee866f097cf07d07bf</p>
         */
        public Builder applicationId(String applicationId) {
            this.putQueryParameter("ApplicationId", applicationId);
            this.applicationId = applicationId;
            return this;
        }

        /**
         * <p>Specifies whether to query only instances that have triggered circuit breaking for protection. If you set this parameter to true, only instances with circuit breaking triggered are returned. If you set this parameter to false or do not specify this parameter, instances are not filtered by circuit breaking status.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder circuitSwitch(Boolean circuitSwitch) {
            this.putQueryParameter("CircuitSwitch", circuitSwitch);
            this.circuitSwitch = circuitSwitch;
            return this;
        }

        /**
         * <p>The list of host IDs.</p>
         */
        public Builder hostIdList(java.util.List<String> hostIdList) {
            this.putQueryParameter("HostIdList", hostIdList);
            this.hostIdList = hostIdList;
            return this;
        }

        /**
         * <p>The hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>myhost</p>
         */
        public Builder hostName(String hostName) {
            this.putQueryParameter("HostName", hostName);
            this.hostName = hostName;
            return this;
        }

        /**
         * <p>The compatibility parameter. This parameter does not take effect. Use HostName instead.</p>
         * 
         * <strong>example:</strong>
         * <p>myhost</p>
         */
        public Builder hostname(String hostname) {
            this.putQueryParameter("Hostname", hostname);
            this.hostname = hostname;
            return this;
        }

        /**
         * <p>The IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>172.20.80.18</p>
         */
        public Builder ip(String ip) {
            this.putQueryParameter("Ip", ip);
            this.ip = ip;
            return this;
        }

        /**
         * <p>The page number to query. Pages start from 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page. Valid values: 1 to 100.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The programming language used by the application. Valid values:</p>
         * <ul>
         * <li>java: Java.</li>
         * <li>nodejs: Node.js.</li>
         * <li>php: PHP.</li>
         * <li>python: Python.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>php</p>
         */
        public Builder raspType(String raspType) {
            this.putQueryParameter("RaspType", raspType);
            this.raspType = raspType;
            return this;
        }

        /**
         * <p>The authorization status of the instance. Valid values:</p>
         * <ul>
         * <li>0: Authorized.</li>
         * <li>1: Unauthorized.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder saleValidity(Integer saleValidity) {
            this.putQueryParameter("SaleValidity", saleValidity);
            this.saleValidity = saleValidity;
            return this;
        }

        /**
         * <p>The instance status. Valid values:</p>
         * <ul>
         * <li>online: Online.</li>
         * <li>offline: Offline.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        public Builder state(String state) {
            this.putQueryParameter("State", state);
            this.state = state;
            return this;
        }

        @Override
        public DescribeSasInstancesRequest build() {
            return new DescribeSasInstancesRequest(this);
        } 

    } 

}
