// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ExportAlertRulesRequest} extends {@link RequestModel}
 *
 * <p>ExportAlertRulesRequest</p>
 */
public class ExportAlertRulesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertRuleIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> alertRuleIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("format")
    private String format;

    private ExportAlertRulesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleIds = builder.alertRuleIds;
        this.format = builder.format;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExportAlertRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return alertRuleIds
     */
    public java.util.List<String> getAlertRuleIds() {
        return this.alertRuleIds;
    }

    /**
     * @return format
     */
    public String getFormat() {
        return this.format;
    }

    public static final class Builder extends Request.Builder<ExportAlertRulesRequest, Builder> {
        private String regionId; 
        private java.util.List<String> alertRuleIds; 
        private String format; 

        private Builder() {
            super();
        } 

        private Builder(ExportAlertRulesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertRuleIds = request.alertRuleIds;
            this.format = request.format;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The list of alert rule IDs to be exported. The query parameter uses a JSON array, and each element is a string.</p>
         * <p>This parameter is required.</p>
         */
        public Builder alertRuleIds(java.util.List<String> alertRuleIds) {
            String alertRuleIdsShrink = shrink(alertRuleIds, "alertRuleIds", "json");
            this.putQueryParameter("alertRuleIds", alertRuleIdsShrink);
            this.alertRuleIds = alertRuleIds;
            return this;
        }

        /**
         * <p>The export format of the alert rules. The value is case-insensitive. By default, <code>json</code> is used to export rules. If you set this parameter to <code>yaml</code>, an empty list is returned. Other values result in a parameter error.</p>
         * 
         * <strong>example:</strong>
         * <p>json</p>
         */
        public Builder format(String format) {
            this.putQueryParameter("format", format);
            this.format = format;
            return this;
        }

        @Override
        public ExportAlertRulesRequest build() {
            return new ExportAlertRulesRequest(this);
        } 

    } 

}
