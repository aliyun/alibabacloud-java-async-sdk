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
 * {@link ListAssetSelectionTargetSupportStatusRequest} extends {@link RequestModel}
 *
 * <p>ListAssetSelectionTargetSupportStatusRequest</p>
 */
public class ListAssetSelectionTargetSupportStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessType")
    private String businessType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetList")
    private java.util.List<String> targetList;

    private ListAssetSelectionTargetSupportStatusRequest(Builder builder) {
        super(builder);
        this.businessType = builder.businessType;
        this.lang = builder.lang;
        this.targetList = builder.targetList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAssetSelectionTargetSupportStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessType
     */
    public String getBusinessType() {
        return this.businessType;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return targetList
     */
    public java.util.List<String> getTargetList() {
        return this.targetList;
    }

    public static final class Builder extends Request.Builder<ListAssetSelectionTargetSupportStatusRequest, Builder> {
        private String businessType; 
        private String lang; 
        private java.util.List<String> targetList; 

        private Builder() {
            super();
        } 

        private Builder(ListAssetSelectionTargetSupportStatusRequest request) {
            super(request);
            this.businessType = request.businessType;
            this.lang = request.lang;
            this.targetList = request.targetList;
        } 

        /**
         * <p>The business type of asset selection. Valid values:</p>
         * <ul>
         * <li><strong>TEST</strong>: Testing.</li>
         * <li><strong>AGENTLESS_CYCLE_CONFIG</strong>: Agentless periodic scan configuration.</li>
         * <li><strong>VIRUS_SCAN_CYCLE_CONFIG</strong>: Periodic virus scan configuration.</li>
         * <li><strong>VIRUS_SCAN_CYCLE_SYSTEM_CONFIG</strong>: Periodic virus scan configuration for system paths.</li>
         * <li><strong>VIRUS_SCAN_CYCLE_CUSTOM_CONFIG</strong>: Periodic virus scan configuration for custom paths.</li>
         * <li><strong>VIRUS_SCAN_ONCE_TASK</strong>: One-time virus scan task.</li>
         * <li><strong>COMMON_GT_BASIC_ONCE_SELECTION</strong>: General paid asset selection.</li>
         * <li><strong>FILE_PROTECT_RULE_SWITCH_TYPE_[ID]</strong>: Core file monitoring.</li>
         * <li><strong>AGENTLESS_SCAN_CYCLE_CONFIG_INSTANCE</strong>: Agentless detection configuration.</li>
         * <li><strong>CSPM_CHECK_SCOPE_CONFIG</strong>: Cloud Security Posture Management (CSPM) check scope configuration.</li>
         * <li><strong>AGENTLESS_SCAN_ONCE_TASK_[ID]</strong>: One-time agentless detection task.</li>
         * <li><strong>UNKNOWN_THREAT_DETECT_CONFIG_[ID]</strong>: Unknown threat detection (EDR) configuration.
         * For values with [ID], append the specific configuration ID. Currently, support verification applies only to the UNKNOWN_THREAT_DETECT_CONFIG_ prefix. All other types are supported by default.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>VIRUS_SCAN_CYCLE_CONFIG</p>
         */
        public Builder businessType(String businessType) {
            this.putQueryParameter("BusinessType", businessType);
            this.businessType = businessType;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The list of assets to query. You can specify up to 100 assets. If this parameter is empty, an empty list is returned. The assets must belong to the current account.</p>
         */
        public Builder targetList(java.util.List<String> targetList) {
            this.putQueryParameter("TargetList", targetList);
            this.targetList = targetList;
            return this;
        }

        @Override
        public ListAssetSelectionTargetSupportStatusRequest build() {
            return new ListAssetSelectionTargetSupportStatusRequest(this);
        } 

    } 

}
