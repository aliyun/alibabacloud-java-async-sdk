// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link StreamingResourceSetting} extends {@link TeaModel}
 *
 * <p>StreamingResourceSetting</p>
 */
public class StreamingResourceSetting extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("basicResourceSetting")
    private BasicResourceSetting basicResourceSetting;

    @com.aliyun.core.annotation.NameInMap("expertResourceSetting")
    private ExpertResourceSetting expertResourceSetting;

    @com.aliyun.core.annotation.NameInMap("resourceSettingMode")
    private String resourceSettingMode;

    private StreamingResourceSetting(Builder builder) {
        this.basicResourceSetting = builder.basicResourceSetting;
        this.expertResourceSetting = builder.expertResourceSetting;
        this.resourceSettingMode = builder.resourceSettingMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StreamingResourceSetting create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return basicResourceSetting
     */
    public BasicResourceSetting getBasicResourceSetting() {
        return this.basicResourceSetting;
    }

    /**
     * @return expertResourceSetting
     */
    public ExpertResourceSetting getExpertResourceSetting() {
        return this.expertResourceSetting;
    }

    /**
     * @return resourceSettingMode
     */
    public String getResourceSettingMode() {
        return this.resourceSettingMode;
    }

    public static final class Builder {
        private BasicResourceSetting basicResourceSetting; 
        private ExpertResourceSetting expertResourceSetting; 
        private String resourceSettingMode; 

        private Builder() {
        } 

        private Builder(StreamingResourceSetting model) {
            this.basicResourceSetting = model.basicResourceSetting;
            this.expertResourceSetting = model.expertResourceSetting;
            this.resourceSettingMode = model.resourceSettingMode;
        } 

        /**
         * <p>The resource settings for basic mode.</p>
         */
        public Builder basicResourceSetting(BasicResourceSetting basicResourceSetting) {
            this.basicResourceSetting = basicResourceSetting;
            return this;
        }

        /**
         * <p>The resource settings for expert mode.</p>
         */
        public Builder expertResourceSetting(ExpertResourceSetting expertResourceSetting) {
            this.expertResourceSetting = expertResourceSetting;
            return this;
        }

        /**
         * <p>The resource mode used in stream mode. Valid values:</p>
         * <ul>
         * <li>EXPERT: expert mode.</li>
         * <li>BASIC: basic mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>EXPERT</p>
         */
        public Builder resourceSettingMode(String resourceSettingMode) {
            this.resourceSettingMode = resourceSettingMode;
            return this;
        }

        public StreamingResourceSetting build() {
            return new StreamingResourceSetting(this);
        } 

    } 

}
