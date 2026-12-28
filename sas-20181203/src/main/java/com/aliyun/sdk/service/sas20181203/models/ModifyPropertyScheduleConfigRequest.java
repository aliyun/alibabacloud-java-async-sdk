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
 * {@link ModifyPropertyScheduleConfigRequest} extends {@link RequestModel}
 *
 * <p>ModifyPropertyScheduleConfigRequest</p>
 */
public class ModifyPropertyScheduleConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduleTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scheduleTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private ModifyPropertyScheduleConfigRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.scheduleTime = builder.scheduleTime;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyPropertyScheduleConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return scheduleTime
     */
    public String getScheduleTime() {
        return this.scheduleTime;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<ModifyPropertyScheduleConfigRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private String scheduleTime; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(ModifyPropertyScheduleConfigRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.scheduleTime = request.scheduleTime;
            this.type = request.type;
        } 

        /**
         * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The collection frequency of Asset Fingerprints. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled. No periodic automatic collection of Asset Fingerprints is performed.</li>
         * <li><strong>1</strong>: collected once every hour</li>
         * <li><strong>3</strong>: collected once every 3 hours</li>
         * <li><strong>12</strong>: collected once every 12 hours</li>
         * <li><strong>24</strong>: collected once a day</li>
         * <li><strong>168</strong>: collected once every 7 days</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder scheduleTime(String scheduleTime) {
            this.putQueryParameter("ScheduleTime", scheduleTime);
            this.scheduleTime = scheduleTime;
            return this;
        }

        /**
         * <p>The type of Asset Fingerprints for which the automatic collection frequency is to be modified. Valid values:</p>
         * <ul>
         * <li><strong>scheduler_port_period</strong>: listening ports</li>
         * <li><strong>scheduler_process_period</strong>: running processes</li>
         * <li><strong>scheduler_account_period</strong>: account assets</li>
         * <li><strong>scheduler_software_period</strong>: software assets</li>
         * <li><strong>scheduler_cron_period</strong>: scheduled tasks</li>
         * <li><strong>scheduler_sca_period</strong>: middleware, databases, and web services</li>
         * <li><strong>scheduler_autorun_period</strong>: startup items</li>
         * <li><strong>scheduler_lkm_period</strong>: kernel modules</li>
         * <li><strong>scheduler_sca_proxy_period</strong>: web sites</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>scheduler_port_period</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public ModifyPropertyScheduleConfigRequest build() {
            return new ModifyPropertyScheduleConfigRequest(this);
        } 

    } 

}
