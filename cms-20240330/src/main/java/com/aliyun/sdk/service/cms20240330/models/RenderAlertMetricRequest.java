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
 * {@link RenderAlertMetricRequest} extends {@link RequestModel}
 *
 * <p>RenderAlertMetricRequest</p>
 */
public class RenderAlertMetricRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("alertMetricId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String alertMetricId;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("filterValues")
    private java.util.List<AlertRuleAlertMetricInputFilterValue> filterValues;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("paramValues")
    private java.util.List<AlertRuleAlertMetricInputParamValue> paramValues;

    private RenderAlertMetricRequest(Builder builder) {
        super(builder);
        this.alertMetricId = builder.alertMetricId;
        this.regionId = builder.regionId;
        this.filterValues = builder.filterValues;
        this.paramValues = builder.paramValues;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RenderAlertMetricRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertMetricId
     */
    public String getAlertMetricId() {
        return this.alertMetricId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return filterValues
     */
    public java.util.List<AlertRuleAlertMetricInputFilterValue> getFilterValues() {
        return this.filterValues;
    }

    /**
     * @return paramValues
     */
    public java.util.List<AlertRuleAlertMetricInputParamValue> getParamValues() {
        return this.paramValues;
    }

    public static final class Builder extends Request.Builder<RenderAlertMetricRequest, Builder> {
        private String alertMetricId; 
        private String regionId; 
        private java.util.List<AlertRuleAlertMetricInputFilterValue> filterValues; 
        private java.util.List<AlertRuleAlertMetricInputParamValue> paramValues; 

        private Builder() {
            super();
        } 

        private Builder(RenderAlertMetricRequest request) {
            super(request);
            this.alertMetricId = request.alertMetricId;
            this.regionId = request.regionId;
            this.filterValues = request.filterValues;
            this.paramValues = request.paramValues;
        } 

        /**
         * <p>The metric group key used to filter metrics under the group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>metric-group-123</p>
         */
        public Builder alertMetricId(String alertMetricId) {
            this.putPathParameter("alertMetricId", alertMetricId);
            this.alertMetricId = alertMetricId;
            return this;
        }

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The filter condition values.</p>
         */
        public Builder filterValues(java.util.List<AlertRuleAlertMetricInputFilterValue> filterValues) {
            String filterValuesShrink = shrink(filterValues, "filterValues", "json");
            this.putQueryParameter("filterValues", filterValuesShrink);
            this.filterValues = filterValues;
            return this;
        }

        /**
         * <p>The actual values of the parameters. This parameter is required if user input is involved, such as INPUT_PARAM or SELECT_PARAM types. Read-only text parameters of the TEXT_PARAM type do not need to be provided.</p>
         */
        public Builder paramValues(java.util.List<AlertRuleAlertMetricInputParamValue> paramValues) {
            String paramValuesShrink = shrink(paramValues, "paramValues", "json");
            this.putQueryParameter("paramValues", paramValuesShrink);
            this.paramValues = paramValues;
            return this;
        }

        @Override
        public RenderAlertMetricRequest build() {
            return new RenderAlertMetricRequest(this);
        } 

    } 

}
