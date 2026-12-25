// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link DownloadControlHintText} extends {@link TeaModel}
 *
 * <p>DownloadControlHintText</p>
 */
public class DownloadControlHintText extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AlertContent")
    private String alertContent;

    @com.aliyun.core.annotation.NameInMap("AlertTitle")
    private String alertTitle;

    private DownloadControlHintText(Builder builder) {
        this.alertContent = builder.alertContent;
        this.alertTitle = builder.alertTitle;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DownloadControlHintText create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertContent
     */
    public String getAlertContent() {
        return this.alertContent;
    }

    /**
     * @return alertTitle
     */
    public String getAlertTitle() {
        return this.alertTitle;
    }

    public static final class Builder {
        private String alertContent; 
        private String alertTitle; 

        private Builder() {
        } 

        private Builder(DownloadControlHintText model) {
            this.alertContent = model.alertContent;
            this.alertTitle = model.alertTitle;
        } 

        /**
         * AlertContent.
         */
        public Builder alertContent(String alertContent) {
            this.alertContent = alertContent;
            return this;
        }

        /**
         * AlertTitle.
         */
        public Builder alertTitle(String alertTitle) {
            this.alertTitle = alertTitle;
            return this;
        }

        public DownloadControlHintText build() {
            return new DownloadControlHintText(this);
        } 

    } 

}
