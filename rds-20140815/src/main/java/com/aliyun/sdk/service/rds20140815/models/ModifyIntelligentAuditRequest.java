// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link ModifyIntelligentAuditRequest} extends {@link RequestModel}
 *
 * <p>ModifyIntelligentAuditRequest</p>
 */
public class ModifyIntelligentAuditRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuditRetentionDays")
    private Integer auditRetentionDays;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuditSwitch")
    @com.aliyun.core.annotation.Validation(required = true)
    private String auditSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeepOldAudit")
    private Boolean keepOldAudit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    private ModifyIntelligentAuditRequest(Builder builder) {
        super(builder);
        this.auditRetentionDays = builder.auditRetentionDays;
        this.auditSwitch = builder.auditSwitch;
        this.DBInstanceName = builder.DBInstanceName;
        this.keepOldAudit = builder.keepOldAudit;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyIntelligentAuditRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return auditRetentionDays
     */
    public Integer getAuditRetentionDays() {
        return this.auditRetentionDays;
    }

    /**
     * @return auditSwitch
     */
    public String getAuditSwitch() {
        return this.auditSwitch;
    }

    /**
     * @return DBInstanceName
     */
    public String getDBInstanceName() {
        return this.DBInstanceName;
    }

    /**
     * @return keepOldAudit
     */
    public Boolean getKeepOldAudit() {
        return this.keepOldAudit;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<ModifyIntelligentAuditRequest, Builder> {
        private Integer auditRetentionDays; 
        private String auditSwitch; 
        private String DBInstanceName; 
        private Boolean keepOldAudit; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyIntelligentAuditRequest request) {
            super(request);
            this.auditRetentionDays = request.auditRetentionDays;
            this.auditSwitch = request.auditSwitch;
            this.DBInstanceName = request.DBInstanceName;
            this.keepOldAudit = request.keepOldAudit;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The retention period of SQL analysis logs, in days. When you enable the feature through the API for the first time, the default value is 7 days. When you modify an existing configuration, omitting this parameter retains the original setting.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder auditRetentionDays(Integer auditRetentionDays) {
            this.putQueryParameter("AuditRetentionDays", auditRetentionDays);
            this.auditRetentionDays = auditRetentionDays;
            return this;
        }

        /**
         * <p>The SQL analysis switch. Valid values:</p>
         * <ul>
         * <li><strong>enable</strong>: enables SQL analysis.</li>
         * <li><strong>disable</strong>: disables SQL analysis.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        public Builder auditSwitch(String auditSwitch) {
            this.putQueryParameter("AuditSwitch", auditSwitch);
            this.auditSwitch = auditSwitch;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-uf6wjk5xxxxxxx</p>
         */
        public Builder DBInstanceName(String DBInstanceName) {
            this.putQueryParameter("DBInstanceName", DBInstanceName);
            this.DBInstanceName = DBInstanceName;
            return this;
        }

        /**
         * <p>Specifies whether to retain the legacy Simple Log Service (SLS) audit log delivery. If this parameter is omitted, the existing configuration is retained. Default value for first-time enabling: <strong>true</strong>. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: retains the legacy SLS audit log delivery.</li>
         * <li><strong>false</strong>: does not retain the legacy SLS audit log delivery.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder keepOldAudit(Boolean keepOldAudit) {
            this.putQueryParameter("KeepOldAudit", keepOldAudit);
            this.keepOldAudit = keepOldAudit;
            return this;
        }

        /**
         * <p>The region ID. You can call DescribeRegions to query the region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public ModifyIntelligentAuditRequest build() {
            return new ModifyIntelligentAuditRequest(this);
        } 

    } 

}
