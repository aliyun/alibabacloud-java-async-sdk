// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ESIngestionConfigurationSource} extends {@link TeaModel}
 *
 * <p>ESIngestionConfigurationSource</p>
 */
public class ESIngestionConfigurationSource extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BootstrapServers")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bootstrapServers;

    @com.aliyun.core.annotation.NameInMap("ConnectorMode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String connectorMode;

    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.NameInMap("Index")
    @com.aliyun.core.annotation.Validation(required = true)
    private String index;

    @com.aliyun.core.annotation.NameInMap("MaxDataDelaySec")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long maxDataDelaySec;

    @com.aliyun.core.annotation.NameInMap("MinFragRangeSec")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long minFragRangeSec;

    @com.aliyun.core.annotation.NameInMap("Password")
    private String password;

    @com.aliyun.core.annotation.NameInMap("Query")
    @com.aliyun.core.annotation.Validation(required = true)
    private String query;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    @com.aliyun.core.annotation.NameInMap("TimeFieldName")
    private String timeFieldName;

    @com.aliyun.core.annotation.NameInMap("TimeFormat")
    private String timeFormat;

    @com.aliyun.core.annotation.NameInMap("TimeZone")
    private String timeZone;

    @com.aliyun.core.annotation.NameInMap("Username")
    private String username;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    private ESIngestionConfigurationSource(Builder builder) {
        this.bootstrapServers = builder.bootstrapServers;
        this.connectorMode = builder.connectorMode;
        this.endTime = builder.endTime;
        this.index = builder.index;
        this.maxDataDelaySec = builder.maxDataDelaySec;
        this.minFragRangeSec = builder.minFragRangeSec;
        this.password = builder.password;
        this.query = builder.query;
        this.startTime = builder.startTime;
        this.timeFieldName = builder.timeFieldName;
        this.timeFormat = builder.timeFormat;
        this.timeZone = builder.timeZone;
        this.username = builder.username;
        this.vpcId = builder.vpcId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ESIngestionConfigurationSource create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bootstrapServers
     */
    public String getBootstrapServers() {
        return this.bootstrapServers;
    }

    /**
     * @return connectorMode
     */
    public String getConnectorMode() {
        return this.connectorMode;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return index
     */
    public String getIndex() {
        return this.index;
    }

    /**
     * @return maxDataDelaySec
     */
    public Long getMaxDataDelaySec() {
        return this.maxDataDelaySec;
    }

    /**
     * @return minFragRangeSec
     */
    public Long getMinFragRangeSec() {
        return this.minFragRangeSec;
    }

    /**
     * @return password
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return timeFieldName
     */
    public String getTimeFieldName() {
        return this.timeFieldName;
    }

    /**
     * @return timeFormat
     */
    public String getTimeFormat() {
        return this.timeFormat;
    }

    /**
     * @return timeZone
     */
    public String getTimeZone() {
        return this.timeZone;
    }

    /**
     * @return username
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    public static final class Builder {
        private String bootstrapServers; 
        private String connectorMode; 
        private Long endTime; 
        private String index; 
        private Long maxDataDelaySec; 
        private Long minFragRangeSec; 
        private String password; 
        private String query; 
        private Long startTime; 
        private String timeFieldName; 
        private String timeFormat; 
        private String timeZone; 
        private String username; 
        private String vpcId; 

        private Builder() {
        } 

        private Builder(ESIngestionConfigurationSource model) {
            this.bootstrapServers = model.bootstrapServers;
            this.connectorMode = model.connectorMode;
            this.endTime = model.endTime;
            this.index = model.index;
            this.maxDataDelaySec = model.maxDataDelaySec;
            this.minFragRangeSec = model.minFragRangeSec;
            this.password = model.password;
            this.query = model.query;
            this.startTime = model.startTime;
            this.timeFieldName = model.timeFieldName;
            this.timeFormat = model.timeFormat;
            this.timeZone = model.timeZone;
            this.username = model.username;
            this.vpcId = model.vpcId;
        } 

        /**
         * <p>The service instance URL.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://es-cluster.example.com:9200">http://es-cluster.example.com:9200</a></p>
         */
        public Builder bootstrapServers(String bootstrapServers) {
            this.bootstrapServers = bootstrapServers;
            return this;
        }

        /**
         * <p>The import mode. Valid values: historical and incremental.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>incremental</p>
         */
        public Builder connectorMode(String connectorMode) {
            this.connectorMode = connectorMode;
            return this;
        }

        /**
         * <p>The end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1742032800000</p>
         */
        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The Elasticsearch index list.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my_application_logs</p>
         */
        public Builder index(String index) {
            this.index = index;
            return this;
        }

        /**
         * <p>The maximum data delay in seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        public Builder maxDataDelaySec(Long maxDataDelaySec) {
            this.maxDataDelaySec = maxDataDelaySec;
            return this;
        }

        /**
         * <p>The interval for checking new data, in seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        public Builder minFragRangeSec(Long minFragRangeSec) {
            this.minFragRangeSec = minFragRangeSec;
            return this;
        }

        /**
         * <p>The Elasticsearch password.</p>
         * 
         * <strong>example:</strong>
         * <p>Password</p>
         */
        public Builder password(String password) {
            this.password = password;
            return this;
        }

        /**
         * <p>The Elasticsearch query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;{&quot;match_all&quot;: {}}&quot;</p>
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * <p>The start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1736666800000</p>
         */
        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The time field.</p>
         * 
         * <strong>example:</strong>
         * <p>@timestamp</p>
         */
        public Builder timeFieldName(String timeFieldName) {
            this.timeFieldName = timeFieldName;
            return this;
        }

        /**
         * <p>The time field format.</p>
         * 
         * <strong>example:</strong>
         * <p>epochMillis</p>
         */
        public Builder timeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }

        /**
         * <p>The time zone of the time field.</p>
         * 
         * <strong>example:</strong>
         * <p>GMT+08:00</p>
         */
        public Builder timeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }

        /**
         * <p>The Elasticsearch username.</p>
         * 
         * <strong>example:</strong>
         * <p>yourUsername</p>
         */
        public Builder username(String username) {
            this.username = username;
            return this;
        }

        /**
         * <p>The VPC-connected instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-nn5xxxxx</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        public ESIngestionConfigurationSource build() {
            return new ESIngestionConfigurationSource(this);
        } 

    } 

}
