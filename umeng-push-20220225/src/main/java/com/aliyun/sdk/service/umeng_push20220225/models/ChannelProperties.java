// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.umeng_push20220225.models;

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
 * {@link ChannelProperties} extends {@link TeaModel}
 *
 * <p>ChannelProperties</p>
 */
public class ChannelProperties extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("channelActivity")
    @com.aliyun.core.annotation.Validation(maxLength = 1024)
    private String channelActivity;

    @com.aliyun.core.annotation.NameInMap("channelFcm")
    private String channelFcm;

    @com.aliyun.core.annotation.NameInMap("harmonyChannelCategory")
    private String harmonyChannelCategory;

    @com.aliyun.core.annotation.NameInMap("huaweiChannelCategory")
    private String huaweiChannelCategory;

    @com.aliyun.core.annotation.NameInMap("huaweiChannelImportance")
    private String huaweiChannelImportance;

    @com.aliyun.core.annotation.NameInMap("huaweiMessageUrgency")
    private String huaweiMessageUrgency;

    @com.aliyun.core.annotation.NameInMap("mainActivity")
    @com.aliyun.core.annotation.Validation(maxLength = 1024)
    private String mainActivity;

    @com.aliyun.core.annotation.NameInMap("oppoCategory")
    private String oppoCategory;

    @com.aliyun.core.annotation.NameInMap("oppoChannelId")
    @com.aliyun.core.annotation.Validation(maxLength = 1024)
    private String oppoChannelId;

    @com.aliyun.core.annotation.NameInMap("oppoMsgTemplate")
    private java.util.Map<String, ?> oppoMsgTemplate;

    @com.aliyun.core.annotation.NameInMap("oppoNotifyLevel")
    private String oppoNotifyLevel;

    @com.aliyun.core.annotation.NameInMap("useHuaweiMessage")
    private String useHuaweiMessage;

    @com.aliyun.core.annotation.NameInMap("useHuaweiPlainMessage")
    private String useHuaweiPlainMessage;

    @com.aliyun.core.annotation.NameInMap("vivoAddBadge")
    private String vivoAddBadge;

    @com.aliyun.core.annotation.NameInMap("vivoCategory")
    private String vivoCategory;

    @com.aliyun.core.annotation.NameInMap("vivoPushMode")
    private String vivoPushMode;

    @com.aliyun.core.annotation.NameInMap("vivoTemplateId")
    private String vivoTemplateId;

    @com.aliyun.core.annotation.NameInMap("vivoTemplateParams")
    private java.util.Map<String, ?> vivoTemplateParams;

    @com.aliyun.core.annotation.NameInMap("xiaomiChannelId")
    @com.aliyun.core.annotation.Validation(maxLength = 1024)
    private String xiaomiChannelId;

    @com.aliyun.core.annotation.NameInMap("xiaomiExtraProperties")
    private java.util.Map<String, ?> xiaomiExtraProperties;

    private ChannelProperties(Builder builder) {
        this.channelActivity = builder.channelActivity;
        this.channelFcm = builder.channelFcm;
        this.harmonyChannelCategory = builder.harmonyChannelCategory;
        this.huaweiChannelCategory = builder.huaweiChannelCategory;
        this.huaweiChannelImportance = builder.huaweiChannelImportance;
        this.huaweiMessageUrgency = builder.huaweiMessageUrgency;
        this.mainActivity = builder.mainActivity;
        this.oppoCategory = builder.oppoCategory;
        this.oppoChannelId = builder.oppoChannelId;
        this.oppoMsgTemplate = builder.oppoMsgTemplate;
        this.oppoNotifyLevel = builder.oppoNotifyLevel;
        this.useHuaweiMessage = builder.useHuaweiMessage;
        this.useHuaweiPlainMessage = builder.useHuaweiPlainMessage;
        this.vivoAddBadge = builder.vivoAddBadge;
        this.vivoCategory = builder.vivoCategory;
        this.vivoPushMode = builder.vivoPushMode;
        this.vivoTemplateId = builder.vivoTemplateId;
        this.vivoTemplateParams = builder.vivoTemplateParams;
        this.xiaomiChannelId = builder.xiaomiChannelId;
        this.xiaomiExtraProperties = builder.xiaomiExtraProperties;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChannelProperties create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return channelActivity
     */
    public String getChannelActivity() {
        return this.channelActivity;
    }

    /**
     * @return channelFcm
     */
    public String getChannelFcm() {
        return this.channelFcm;
    }

    /**
     * @return harmonyChannelCategory
     */
    public String getHarmonyChannelCategory() {
        return this.harmonyChannelCategory;
    }

    /**
     * @return huaweiChannelCategory
     */
    public String getHuaweiChannelCategory() {
        return this.huaweiChannelCategory;
    }

    /**
     * @return huaweiChannelImportance
     */
    public String getHuaweiChannelImportance() {
        return this.huaweiChannelImportance;
    }

    /**
     * @return huaweiMessageUrgency
     */
    public String getHuaweiMessageUrgency() {
        return this.huaweiMessageUrgency;
    }

    /**
     * @return mainActivity
     */
    public String getMainActivity() {
        return this.mainActivity;
    }

    /**
     * @return oppoCategory
     */
    public String getOppoCategory() {
        return this.oppoCategory;
    }

    /**
     * @return oppoChannelId
     */
    public String getOppoChannelId() {
        return this.oppoChannelId;
    }

    /**
     * @return oppoMsgTemplate
     */
    public java.util.Map<String, ?> getOppoMsgTemplate() {
        return this.oppoMsgTemplate;
    }

    /**
     * @return oppoNotifyLevel
     */
    public String getOppoNotifyLevel() {
        return this.oppoNotifyLevel;
    }

    /**
     * @return useHuaweiMessage
     */
    public String getUseHuaweiMessage() {
        return this.useHuaweiMessage;
    }

    /**
     * @return useHuaweiPlainMessage
     */
    public String getUseHuaweiPlainMessage() {
        return this.useHuaweiPlainMessage;
    }

    /**
     * @return vivoAddBadge
     */
    public String getVivoAddBadge() {
        return this.vivoAddBadge;
    }

    /**
     * @return vivoCategory
     */
    public String getVivoCategory() {
        return this.vivoCategory;
    }

    /**
     * @return vivoPushMode
     */
    public String getVivoPushMode() {
        return this.vivoPushMode;
    }

    /**
     * @return vivoTemplateId
     */
    public String getVivoTemplateId() {
        return this.vivoTemplateId;
    }

    /**
     * @return vivoTemplateParams
     */
    public java.util.Map<String, ?> getVivoTemplateParams() {
        return this.vivoTemplateParams;
    }

    /**
     * @return xiaomiChannelId
     */
    public String getXiaomiChannelId() {
        return this.xiaomiChannelId;
    }

    /**
     * @return xiaomiExtraProperties
     */
    public java.util.Map<String, ?> getXiaomiExtraProperties() {
        return this.xiaomiExtraProperties;
    }

    public static final class Builder {
        private String channelActivity; 
        private String channelFcm; 
        private String harmonyChannelCategory; 
        private String huaweiChannelCategory; 
        private String huaweiChannelImportance; 
        private String huaweiMessageUrgency; 
        private String mainActivity; 
        private String oppoCategory; 
        private String oppoChannelId; 
        private java.util.Map<String, ?> oppoMsgTemplate; 
        private String oppoNotifyLevel; 
        private String useHuaweiMessage; 
        private String useHuaweiPlainMessage; 
        private String vivoAddBadge; 
        private String vivoCategory; 
        private String vivoPushMode; 
        private String vivoTemplateId; 
        private java.util.Map<String, ?> vivoTemplateParams; 
        private String xiaomiChannelId; 
        private java.util.Map<String, ?> xiaomiExtraProperties; 

        private Builder() {
        } 

        private Builder(ChannelProperties model) {
            this.channelActivity = model.channelActivity;
            this.channelFcm = model.channelFcm;
            this.harmonyChannelCategory = model.harmonyChannelCategory;
            this.huaweiChannelCategory = model.huaweiChannelCategory;
            this.huaweiChannelImportance = model.huaweiChannelImportance;
            this.huaweiMessageUrgency = model.huaweiMessageUrgency;
            this.mainActivity = model.mainActivity;
            this.oppoCategory = model.oppoCategory;
            this.oppoChannelId = model.oppoChannelId;
            this.oppoMsgTemplate = model.oppoMsgTemplate;
            this.oppoNotifyLevel = model.oppoNotifyLevel;
            this.useHuaweiMessage = model.useHuaweiMessage;
            this.useHuaweiPlainMessage = model.useHuaweiPlainMessage;
            this.vivoAddBadge = model.vivoAddBadge;
            this.vivoCategory = model.vivoCategory;
            this.vivoPushMode = model.vivoPushMode;
            this.vivoTemplateId = model.vivoTemplateId;
            this.vivoTemplateParams = model.vivoTemplateParams;
            this.xiaomiChannelId = model.xiaomiChannelId;
            this.xiaomiExtraProperties = model.xiaomiExtraProperties;
        } 

        /**
         * channelActivity.
         */
        public Builder channelActivity(String channelActivity) {
            this.channelActivity = channelActivity;
            return this;
        }

        /**
         * channelFcm.
         */
        public Builder channelFcm(String channelFcm) {
            this.channelFcm = channelFcm;
            return this;
        }

        /**
         * harmonyChannelCategory.
         */
        public Builder harmonyChannelCategory(String harmonyChannelCategory) {
            this.harmonyChannelCategory = harmonyChannelCategory;
            return this;
        }

        /**
         * huaweiChannelCategory.
         */
        public Builder huaweiChannelCategory(String huaweiChannelCategory) {
            this.huaweiChannelCategory = huaweiChannelCategory;
            return this;
        }

        /**
         * huaweiChannelImportance.
         */
        public Builder huaweiChannelImportance(String huaweiChannelImportance) {
            this.huaweiChannelImportance = huaweiChannelImportance;
            return this;
        }

        /**
         * huaweiMessageUrgency.
         */
        public Builder huaweiMessageUrgency(String huaweiMessageUrgency) {
            this.huaweiMessageUrgency = huaweiMessageUrgency;
            return this;
        }

        /**
         * mainActivity.
         */
        public Builder mainActivity(String mainActivity) {
            this.mainActivity = mainActivity;
            return this;
        }

        /**
         * oppoCategory.
         */
        public Builder oppoCategory(String oppoCategory) {
            this.oppoCategory = oppoCategory;
            return this;
        }

        /**
         * oppoChannelId.
         */
        public Builder oppoChannelId(String oppoChannelId) {
            this.oppoChannelId = oppoChannelId;
            return this;
        }

        /**
         * oppoMsgTemplate.
         */
        public Builder oppoMsgTemplate(java.util.Map<String, ?> oppoMsgTemplate) {
            this.oppoMsgTemplate = oppoMsgTemplate;
            return this;
        }

        /**
         * oppoNotifyLevel.
         */
        public Builder oppoNotifyLevel(String oppoNotifyLevel) {
            this.oppoNotifyLevel = oppoNotifyLevel;
            return this;
        }

        /**
         * useHuaweiMessage.
         */
        public Builder useHuaweiMessage(String useHuaweiMessage) {
            this.useHuaweiMessage = useHuaweiMessage;
            return this;
        }

        /**
         * useHuaweiPlainMessage.
         */
        public Builder useHuaweiPlainMessage(String useHuaweiPlainMessage) {
            this.useHuaweiPlainMessage = useHuaweiPlainMessage;
            return this;
        }

        /**
         * vivoAddBadge.
         */
        public Builder vivoAddBadge(String vivoAddBadge) {
            this.vivoAddBadge = vivoAddBadge;
            return this;
        }

        /**
         * vivoCategory.
         */
        public Builder vivoCategory(String vivoCategory) {
            this.vivoCategory = vivoCategory;
            return this;
        }

        /**
         * vivoPushMode.
         */
        public Builder vivoPushMode(String vivoPushMode) {
            this.vivoPushMode = vivoPushMode;
            return this;
        }

        /**
         * vivoTemplateId.
         */
        public Builder vivoTemplateId(String vivoTemplateId) {
            this.vivoTemplateId = vivoTemplateId;
            return this;
        }

        /**
         * vivoTemplateParams.
         */
        public Builder vivoTemplateParams(java.util.Map<String, ?> vivoTemplateParams) {
            this.vivoTemplateParams = vivoTemplateParams;
            return this;
        }

        /**
         * xiaomiChannelId.
         */
        public Builder xiaomiChannelId(String xiaomiChannelId) {
            this.xiaomiChannelId = xiaomiChannelId;
            return this;
        }

        /**
         * xiaomiExtraProperties.
         */
        public Builder xiaomiExtraProperties(java.util.Map<String, ?> xiaomiExtraProperties) {
            this.xiaomiExtraProperties = xiaomiExtraProperties;
            return this;
        }

        public ChannelProperties build() {
            return new ChannelProperties(this);
        } 

    } 

}
