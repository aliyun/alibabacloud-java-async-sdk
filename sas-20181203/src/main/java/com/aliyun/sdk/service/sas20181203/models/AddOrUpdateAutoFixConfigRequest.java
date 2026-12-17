// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link AddOrUpdateAutoFixConfigRequest} extends {@link RequestModel}
 *
 * <p>AddOrUpdateAutoFixConfigRequest</p>
 */
public class AddOrUpdateAutoFixConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllUuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer allUuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigId")
    private String configId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Enable")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer enable;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Necessity")
    private String necessity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NeedSnapshot")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer needSnapshot;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PeriodUnit")
    private String periodUnit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Rules")
    private String rules;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SnapshotName")
    private String snapshotName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SnapshotTime")
    private Integer snapshotTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetEndTime")
    private Integer targetEndTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetStartTime")
    private Integer targetStartTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private AddOrUpdateAutoFixConfigRequest(Builder builder) {
        super(builder);
        this.allUuid = builder.allUuid;
        this.clientToken = builder.clientToken;
        this.configId = builder.configId;
        this.enable = builder.enable;
        this.necessity = builder.necessity;
        this.needSnapshot = builder.needSnapshot;
        this.periodUnit = builder.periodUnit;
        this.rules = builder.rules;
        this.snapshotName = builder.snapshotName;
        this.snapshotTime = builder.snapshotTime;
        this.startTime = builder.startTime;
        this.targetEndTime = builder.targetEndTime;
        this.targetStartTime = builder.targetStartTime;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddOrUpdateAutoFixConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allUuid
     */
    public Integer getAllUuid() {
        return this.allUuid;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return configId
     */
    public String getConfigId() {
        return this.configId;
    }

    /**
     * @return enable
     */
    public Integer getEnable() {
        return this.enable;
    }

    /**
     * @return necessity
     */
    public String getNecessity() {
        return this.necessity;
    }

    /**
     * @return needSnapshot
     */
    public Integer getNeedSnapshot() {
        return this.needSnapshot;
    }

    /**
     * @return periodUnit
     */
    public String getPeriodUnit() {
        return this.periodUnit;
    }

    /**
     * @return rules
     */
    public String getRules() {
        return this.rules;
    }

    /**
     * @return snapshotName
     */
    public String getSnapshotName() {
        return this.snapshotName;
    }

    /**
     * @return snapshotTime
     */
    public Integer getSnapshotTime() {
        return this.snapshotTime;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return targetEndTime
     */
    public Integer getTargetEndTime() {
        return this.targetEndTime;
    }

    /**
     * @return targetStartTime
     */
    public Integer getTargetStartTime() {
        return this.targetStartTime;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<AddOrUpdateAutoFixConfigRequest, Builder> {
        private Integer allUuid; 
        private String clientToken; 
        private String configId; 
        private Integer enable; 
        private String necessity; 
        private Integer needSnapshot; 
        private String periodUnit; 
        private String rules; 
        private String snapshotName; 
        private Integer snapshotTime; 
        private Long startTime; 
        private Integer targetEndTime; 
        private Integer targetStartTime; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(AddOrUpdateAutoFixConfigRequest request) {
            super(request);
            this.allUuid = request.allUuid;
            this.clientToken = request.clientToken;
            this.configId = request.configId;
            this.enable = request.enable;
            this.necessity = request.necessity;
            this.needSnapshot = request.needSnapshot;
            this.periodUnit = request.periodUnit;
            this.rules = request.rules;
            this.snapshotName = request.snapshotName;
            this.snapshotTime = request.snapshotTime;
            this.startTime = request.startTime;
            this.targetEndTime = request.targetEndTime;
            this.targetStartTime = request.targetStartTime;
            this.type = request.type;
        } 

        /**
         * <p>Specifies whether the configuration applies to all assets. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: No. The configuration applies only to the assets specified by Uuids.</li>
         * <li><strong>1</strong>: Yes.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder allUuid(Integer allUuid) {
            this.putQueryParameter("AllUuid", allUuid);
            this.allUuid = allUuid;
            return this;
        }

        /**
         * <p>The idempotency parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The ID of the automatic fix configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder configId(String configId) {
            this.putQueryParameter("ConfigId", configId);
            this.configId = configId;
            return this;
        }

        /**
         * <p>Specifies whether the automatic fix configuration is enabled. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder enable(Integer enable) {
            this.putQueryParameter("Enable", enable);
            this.enable = enable;
            return this;
        }

        /**
         * <p>The priority levels of the vulnerabilities to be fixed. Separate multiple levels with commas (,). Valid values:</p>
         * <ul>
         * <li><strong>asap</strong>: High priority.</li>
         * <li><strong>later</strong>: Medium priority.</li>
         * <li><strong>nntf</strong>: Low priority.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>asap,later,nntf</p>
         */
        public Builder necessity(String necessity) {
            this.putQueryParameter("Necessity", necessity);
            this.necessity = necessity;
            return this;
        }

        /**
         * <p>Specifies whether to create a snapshot before the fix. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Do not create a snapshot.</li>
         * <li><strong>1</strong>: Create a snapshot.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder needSnapshot(Integer needSnapshot) {
            this.putQueryParameter("NeedSnapshot", needSnapshot);
            this.needSnapshot = needSnapshot;
            return this;
        }

        /**
         * <p>The unit of the fix cycle. Valid values:</p>
         * <ul>
         * <li><strong>day</strong>: Day.</li>
         * <li><strong>week</strong>: Week. Default value: day.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        public Builder periodUnit(String periodUnit) {
            this.putQueryParameter("PeriodUnit", periodUnit);
            this.periodUnit = periodUnit;
            return this;
        }

        /**
         * <p>The list of vulnerability rules for automatic fixes. The value is a JSON string. Array elements include type (vulnerability type) and name (vulnerability name).</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;cve&quot;,&quot;name&quot;:&quot;anolisos:8.4:ANSA-2022:0001&quot;}]</p>
         */
        public Builder rules(String rules) {
            this.putQueryParameter("Rules", rules);
            this.rules = rules;
            return this;
        }

        /**
         * <p>The name of the snapshot to be created when the fix operation is executed.</p>
         * 
         * <strong>example:</strong>
         * <p>sas_fix_2024-12-04</p>
         */
        public Builder snapshotName(String snapshotName) {
            this.putQueryParameter("SnapshotName", snapshotName);
            this.snapshotName = snapshotName;
            return this;
        }

        /**
         * <p>The retention period of the snapshot created before the fix. Unit: days.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder snapshotTime(Integer snapshotTime) {
            this.putQueryParameter("SnapshotTime", snapshotTime);
            this.snapshotTime = snapshotTime;
            return this;
        }

        /**
         * <p>The start time of the automatic fix task. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1657244824669</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The end hour of the daily execution window for the fix task. Valid values: 0 to 24. Default value: 24. Unit: hours.</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        public Builder targetEndTime(Integer targetEndTime) {
            this.putQueryParameter("TargetEndTime", targetEndTime);
            this.targetEndTime = targetEndTime;
            return this;
        }

        /**
         * <p>The start hour of the daily execution window for the fix task. Valid values: 0 to 24. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder targetStartTime(Integer targetStartTime) {
            this.putQueryParameter("TargetStartTime", targetStartTime);
            this.targetStartTime = targetStartTime;
            return this;
        }

        /**
         * <p>The type of the automatic fix task. Valid values:</p>
         * <ul>
         * <li><strong>cron</strong>: Periodic task.</li>
         * <li><strong>once</strong>: One-time task.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cron</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public AddOrUpdateAutoFixConfigRequest build() {
            return new AddOrUpdateAutoFixConfigRequest(this);
        } 

    } 

}
