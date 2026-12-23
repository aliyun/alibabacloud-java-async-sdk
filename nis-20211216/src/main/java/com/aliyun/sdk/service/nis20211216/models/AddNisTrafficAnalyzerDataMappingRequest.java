// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nis20211216.models;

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
 * {@link AddNisTrafficAnalyzerDataMappingRequest} extends {@link RequestModel}
 *
 * <p>AddNisTrafficAnalyzerDataMappingRequest</p>
 */
public class AddNisTrafficAnalyzerDataMappingRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceId")
    private String dataSourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceOwnerId")
    private String dataSourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceRegionId")
    private String dataSourceRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceType")
    private String dataSourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MappingName")
    private String mappingName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrafficAnalyzerId")
    private String trafficAnalyzerId;

    private AddNisTrafficAnalyzerDataMappingRequest(Builder builder) {
        super(builder);
        this.dataSourceId = builder.dataSourceId;
        this.dataSourceOwnerId = builder.dataSourceOwnerId;
        this.dataSourceRegionId = builder.dataSourceRegionId;
        this.dataSourceType = builder.dataSourceType;
        this.dryRun = builder.dryRun;
        this.mappingName = builder.mappingName;
        this.trafficAnalyzerId = builder.trafficAnalyzerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddNisTrafficAnalyzerDataMappingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataSourceId
     */
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    /**
     * @return dataSourceOwnerId
     */
    public String getDataSourceOwnerId() {
        return this.dataSourceOwnerId;
    }

    /**
     * @return dataSourceRegionId
     */
    public String getDataSourceRegionId() {
        return this.dataSourceRegionId;
    }

    /**
     * @return dataSourceType
     */
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return mappingName
     */
    public String getMappingName() {
        return this.mappingName;
    }

    /**
     * @return trafficAnalyzerId
     */
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

    public static final class Builder extends Request.Builder<AddNisTrafficAnalyzerDataMappingRequest, Builder> {
        private String dataSourceId; 
        private String dataSourceOwnerId; 
        private String dataSourceRegionId; 
        private String dataSourceType; 
        private Boolean dryRun; 
        private String mappingName; 
        private String trafficAnalyzerId; 

        private Builder() {
            super();
        } 

        private Builder(AddNisTrafficAnalyzerDataMappingRequest request) {
            super(request);
            this.dataSourceId = request.dataSourceId;
            this.dataSourceOwnerId = request.dataSourceOwnerId;
            this.dataSourceRegionId = request.dataSourceRegionId;
            this.dataSourceType = request.dataSourceType;
            this.dryRun = request.dryRun;
            this.mappingName = request.mappingName;
            this.trafficAnalyzerId = request.trafficAnalyzerId;
        } 

        /**
         * <p>待关联的数据源 ID。业务必填。TrFlowlog 和 VpcFlowlog 填写流日志 ID，不能填写转发路由器、VPC 或交换机 ID；CbwpMetric 填写共享带宽实例 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>fl-bp1example****</p>
         */
        public Builder dataSourceId(String dataSourceId) {
            this.putQueryParameter("DataSourceId", dataSourceId);
            this.dataSourceId = dataSourceId;
            return this;
        }

        /**
         * <p>数据源所属账号 ID，使用数字字符串。当前账号接入可不传；该参数不提供跨账号访问授权。</p>
         * 
         * <strong>example:</strong>
         * <p>190681413861****</p>
         */
        public Builder dataSourceOwnerId(String dataSourceOwnerId) {
            this.putQueryParameter("DataSourceOwnerId", dataSourceOwnerId);
            this.dataSourceOwnerId = dataSourceOwnerId;
            return this;
        }

        /**
         * <p>数据源所在的地域 ID。业务必填。请填写数据源的实际地域，且该地域需支持所选类型的数据源接入。</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder dataSourceRegionId(String dataSourceRegionId) {
            this.putQueryParameter("DataSourceRegionId", dataSourceRegionId);
            this.dataSourceRegionId = dataSourceRegionId;
            return this;
        }

        /**
         * <p>业务必填。数据源类型，区分大小写。</p>
         * <ul>
         * <li><code>TrFlowlog</code>：转发路由器流日志。</li>
         * <li><code>VpcFlowlog</code>：VPC 流日志。</li>
         * <li><code>CbwpMetric</code>：共享带宽指标数据。</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>VpcFlowlog</p>
         */
        public Builder dataSourceType(String dataSourceType) {
            this.putQueryParameter("DataSourceType", dataSourceType);
            this.dataSourceType = dataSourceType;
            return this;
        }

        /**
         * <p>是否只校验请求。</p>
         * <ul>
         * <li><code>true</code>：校验参数、资源归属和接入条件，不创建映射；校验通过返回错误码 <code>DryRunOperation</code>。</li>
         * <li><code>false</code> 或不传：执行添加。</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>数据源映射的名称，用于识别该关联。</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-flowlog-main</p>
         */
        public Builder mappingName(String mappingName) {
            this.putQueryParameter("MappingName", mappingName);
            this.mappingName = mappingName;
            return this;
        }

        /**
         * <p>流量分析器 ID。业务必填，不能省略。分析器需属于当前调用账号且处于允许添加数据源的状态。</p>
         * 
         * <strong>example:</strong>
         * <p>nta-e821ed6cdb504a4e****</p>
         */
        public Builder trafficAnalyzerId(String trafficAnalyzerId) {
            this.putQueryParameter("TrafficAnalyzerId", trafficAnalyzerId);
            this.trafficAnalyzerId = trafficAnalyzerId;
            return this;
        }

        @Override
        public AddNisTrafficAnalyzerDataMappingRequest build() {
            return new AddNisTrafficAnalyzerDataMappingRequest(this);
        } 

    } 

}
