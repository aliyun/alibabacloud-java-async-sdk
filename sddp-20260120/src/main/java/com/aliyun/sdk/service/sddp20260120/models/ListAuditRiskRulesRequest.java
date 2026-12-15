// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sddp20260120.models;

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
 * {@link ListAuditRiskRulesRequest} extends {@link RequestModel}
 *
 * <p>ListAuditRiskRulesRequest</p>
 */
public class ListAuditRiskRulesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlarmSource")
    private String alarmSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandleEndTime")
    private Long handleEndTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandleStartTime")
    private Long handleStartTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandleStatus")
    private String handleStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductCode")
    private String productCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleCategoryId")
    private Integer ruleCategoryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleCategoryIds")
    private String ruleCategoryIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleId")
    private Long ruleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleName")
    private String ruleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WarnLevel")
    private Integer warnLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WarnLevelName")
    private String warnLevelName;

    private ListAuditRiskRulesRequest(Builder builder) {
        super(builder);
        this.alarmSource = builder.alarmSource;
        this.currentPage = builder.currentPage;
        this.handleEndTime = builder.handleEndTime;
        this.handleStartTime = builder.handleStartTime;
        this.handleStatus = builder.handleStatus;
        this.instanceId = builder.instanceId;
        this.pageSize = builder.pageSize;
        this.productCode = builder.productCode;
        this.ruleCategoryId = builder.ruleCategoryId;
        this.ruleCategoryIds = builder.ruleCategoryIds;
        this.ruleId = builder.ruleId;
        this.ruleName = builder.ruleName;
        this.warnLevel = builder.warnLevel;
        this.warnLevelName = builder.warnLevelName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAuditRiskRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alarmSource
     */
    public String getAlarmSource() {
        return this.alarmSource;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return handleEndTime
     */
    public Long getHandleEndTime() {
        return this.handleEndTime;
    }

    /**
     * @return handleStartTime
     */
    public Long getHandleStartTime() {
        return this.handleStartTime;
    }

    /**
     * @return handleStatus
     */
    public String getHandleStatus() {
        return this.handleStatus;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return productCode
     */
    public String getProductCode() {
        return this.productCode;
    }

    /**
     * @return ruleCategoryId
     */
    public Integer getRuleCategoryId() {
        return this.ruleCategoryId;
    }

    /**
     * @return ruleCategoryIds
     */
    public String getRuleCategoryIds() {
        return this.ruleCategoryIds;
    }

    /**
     * @return ruleId
     */
    public Long getRuleId() {
        return this.ruleId;
    }

    /**
     * @return ruleName
     */
    public String getRuleName() {
        return this.ruleName;
    }

    /**
     * @return warnLevel
     */
    public Integer getWarnLevel() {
        return this.warnLevel;
    }

    /**
     * @return warnLevelName
     */
    public String getWarnLevelName() {
        return this.warnLevelName;
    }

    public static final class Builder extends Request.Builder<ListAuditRiskRulesRequest, Builder> {
        private String alarmSource; 
        private Integer currentPage; 
        private Long handleEndTime; 
        private Long handleStartTime; 
        private String handleStatus; 
        private String instanceId; 
        private Integer pageSize; 
        private String productCode; 
        private Integer ruleCategoryId; 
        private String ruleCategoryIds; 
        private Long ruleId; 
        private String ruleName; 
        private Integer warnLevel; 
        private String warnLevelName; 

        private Builder() {
            super();
        } 

        private Builder(ListAuditRiskRulesRequest request) {
            super(request);
            this.alarmSource = request.alarmSource;
            this.currentPage = request.currentPage;
            this.handleEndTime = request.handleEndTime;
            this.handleStartTime = request.handleStartTime;
            this.handleStatus = request.handleStatus;
            this.instanceId = request.instanceId;
            this.pageSize = request.pageSize;
            this.productCode = request.productCode;
            this.ruleCategoryId = request.ruleCategoryId;
            this.ruleCategoryIds = request.ruleCategoryIds;
            this.ruleId = request.ruleId;
            this.ruleName = request.ruleName;
            this.warnLevel = request.warnLevel;
            this.warnLevelName = request.warnLevelName;
        } 

        /**
         * <p>The alert source used for filtering. Valid values: <code>DSC</code> (audit alerts) and <code>DSC_SLOW_SQL</code> (slow query logs).</p>
         * 
         * <strong>example:</strong>
         * <p>DSC</p>
         */
        public Builder alarmSource(String alarmSource) {
            this.putQueryParameter("AlarmSource", alarmSource);
            this.alarmSource = alarmSource;
            return this;
        }

        /**
         * <p>The page number to query. The starting value and default value are both <code>1</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The end time for filtering by handling time. The value is a UNIX timestamp in milliseconds. Only records with a handling time less than this value are matched.</p>
         * 
         * <strong>example:</strong>
         * <p>1794441600000</p>
         */
        public Builder handleEndTime(Long handleEndTime) {
            this.putQueryParameter("HandleEndTime", handleEndTime);
            this.handleEndTime = handleEndTime;
            return this;
        }

        /**
         * <p>The start time for filtering by handling time. The value is a UNIX timestamp in milliseconds. Only records with a handling time greater than or equal to this value are matched.</p>
         * 
         * <strong>example:</strong>
         * <p>1794355200000</p>
         */
        public Builder handleStartTime(Long handleStartTime) {
            this.putQueryParameter("HandleStartTime", handleStartTime);
            this.handleStartTime = handleStartTime;
            return this;
        }

        /**
         * <p>The risk handling status used for filtering. Valid values: <code>UNPROCESSED</code> (unhandled), <code>PROCESSING</code> (handling), <code>PROCESSED</code> (handled), <code>PART_PROCESSED</code> (partially handled), and <code>FAIL_PROCESSED</code> (handling failed).</p>
         * 
         * <strong>example:</strong>
         * <p>PROCESSED</p>
         */
        public Builder handleStatus(String handleStatus) {
            this.putQueryParameter("HandleStatus", handleStatus);
            this.handleStatus = handleStatus;
            return this;
        }

        /**
         * <p>The ID of the asset instance used for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-2ze1abcdefgh****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The number of rule records returned per page. Default value: <code>10</code>. Maximum value: <code>50</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The code of the cloud service used for filtering. Valid values: <code>ODPS</code>, <code>OSS</code>, <code>ADS</code>, <code>OTS</code>, <code>RDS</code>, <code>SelfDB</code>, <code>DRDS</code>, <code>POLARDB</code>, <code>GPDB</code>, <code>OB</code>, <code>MongoDB</code>, <code>PPAS</code>, <code>DataHub</code>, <code>CDP</code>, <code>DbAudit</code>, <code>DataWorks</code>, <code>Redis</code>, <code>Dataphin</code>, <code>PolarDBX2</code>, <code>SLS</code>, <code>CPFS</code>, <code>Lindorm</code>, <code>AiAgent</code>, and <code>NAS</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>ODPS</p>
         */
        public Builder productCode(String productCode) {
            this.putQueryParameter("ProductCode", productCode);
            this.productCode = productCode;
            return this;
        }

        /**
         * <p>The ID of the rule category used for filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        public Builder ruleCategoryId(Integer ruleCategoryId) {
            this.putQueryParameter("RuleCategoryId", ruleCategoryId);
            this.ruleCategoryId = ruleCategoryId;
            return this;
        }

        /**
         * <p>The IDs of the rule categories used for filtering. Separate multiple IDs with commas (<code>,</code>). Example: <code>14,9</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>14,9</p>
         */
        public Builder ruleCategoryIds(String ruleCategoryIds) {
            this.putQueryParameter("RuleCategoryIds", ruleCategoryIds);
            this.ruleCategoryIds = ruleCategoryIds;
            return this;
        }

        /**
         * <p>The ID of the audit risk rule to query.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder ruleId(Long ruleId) {
            this.putQueryParameter("RuleId", ruleId);
            this.ruleId = ruleId;
            return this;
        }

        /**
         * <p>The name of the audit risk rule used for filtering. Fuzzy search is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>Anomalous operation</p>
         */
        public Builder ruleName(String ruleName) {
            this.putQueryParameter("RuleName", ruleName);
            this.ruleName = ruleName;
            return this;
        }

        /**
         * <p>The risk level code used for filtering. Valid values: <code>1</code> (low risk), <code>2</code> (medium risk), and <code>3</code> (high risk).</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder warnLevel(Integer warnLevel) {
            this.putQueryParameter("WarnLevel", warnLevel);
            this.warnLevel = warnLevel;
            return this;
        }

        /**
         * <p>The English name of the risk level used for filtering. Valid values: <code>Low</code> (low risk), <code>Middle</code> (medium risk), and <code>High</code> (high risk).</p>
         * 
         * <strong>example:</strong>
         * <p>High</p>
         */
        public Builder warnLevelName(String warnLevelName) {
            this.putQueryParameter("WarnLevelName", warnLevelName);
            this.warnLevelName = warnLevelName;
            return this;
        }

        @Override
        public ListAuditRiskRulesRequest build() {
            return new ListAuditRiskRulesRequest(this);
        } 

    } 

}
