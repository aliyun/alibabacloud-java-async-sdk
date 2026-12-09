// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link DescribeHanaRetentionSettingResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeHanaRetentionSettingResponseBody</p>
 */
public class DescribeHanaRetentionSettingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("DatabaseName")
    private String databaseName;

    @com.aliyun.core.annotation.NameInMap("Disabled")
    private Boolean disabled;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RetentionDays")
    private Long retentionDays;

    @com.aliyun.core.annotation.NameInMap("Schedule")
    private String schedule;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("VaultId")
    private String vaultId;

    private DescribeHanaRetentionSettingResponseBody(Builder builder) {
        this.clusterId = builder.clusterId;
        this.code = builder.code;
        this.databaseName = builder.databaseName;
        this.disabled = builder.disabled;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.retentionDays = builder.retentionDays;
        this.schedule = builder.schedule;
        this.success = builder.success;
        this.vaultId = builder.vaultId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeHanaRetentionSettingResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return databaseName
     */
    public String getDatabaseName() {
        return this.databaseName;
    }

    /**
     * @return disabled
     */
    public Boolean getDisabled() {
        return this.disabled;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return retentionDays
     */
    public Long getRetentionDays() {
        return this.retentionDays;
    }

    /**
     * @return schedule
     */
    public String getSchedule() {
        return this.schedule;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return vaultId
     */
    public String getVaultId() {
        return this.vaultId;
    }

    public static final class Builder {
        private String clusterId; 
        private String code; 
        private String databaseName; 
        private Boolean disabled; 
        private String message; 
        private String requestId; 
        private Long retentionDays; 
        private String schedule; 
        private Boolean success; 
        private String vaultId; 

        private Builder() {
        } 

        private Builder(DescribeHanaRetentionSettingResponseBody model) {
            this.clusterId = model.clusterId;
            this.code = model.code;
            this.databaseName = model.databaseName;
            this.disabled = model.disabled;
            this.message = model.message;
            this.requestId = model.requestId;
            this.retentionDays = model.retentionDays;
            this.schedule = model.schedule;
            this.success = model.success;
            this.vaultId = model.vaultId;
        } 

        /**
         * <p>The SAP HANA instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cl-0003jyv******fsku5m</p>
         */
        public Builder clusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The return code. A value of 200 indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>Q01</p>
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * <p>Indicates whether backups are permanently retained. Valid values:</p>
         * <ul>
         * <li>true: Backups are permanently retained.</li>
         * <li>false: Backups are not permanently retained and are retained for the number of days specified by RetentionDays.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder disabled(Boolean disabled) {
            this.disabled = disabled;
            return this;
        }

        /**
         * <p>The returned message. If the request is successful, successful is returned. If the request fails, an error message is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>280DD872-EE25-52E8-9CB4-491067173DD0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The number of days for which backups are retained. If Disabled is set to false, backups are retained for the number of days specified by this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>3650</p>
         */
        public Builder retentionDays(Long retentionDays) {
            this.retentionDays = retentionDays;
            return this;
        }

        /**
         * <p>The policy for updating the retention period. Valid format: <code>I|{startTime}|{interval}</code>, which indicates that the retention period is updated at an interval of {interval} starting from {startTime}.</p>
         * <ul>
         * <li>startTime: the start time of the backup. The value is a UNIX timestamp. Unit: seconds.</li>
         * <li>interval: the ISO 8601 time interval. For example, PT1H indicates an interval of one hour, and P1D indicates an interval of one day.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>I|0|P1D</p>
         */
        public Builder schedule(String schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.</li>
         * <li>false: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The ID of the backup vault.</p>
         * 
         * <strong>example:</strong>
         * <p>v-0006wkn7******zkn</p>
         */
        public Builder vaultId(String vaultId) {
            this.vaultId = vaultId;
            return this;
        }

        public DescribeHanaRetentionSettingResponseBody build() {
            return new DescribeHanaRetentionSettingResponseBody(this);
        } 

    } 

}
