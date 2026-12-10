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
 * {@link AlertTargetConflictCountsByType} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictCountsByType</p>
 */
public class AlertTargetConflictCountsByType extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alertRobot")
    private Long alertRobot;

    @com.aliyun.core.annotation.NameInMap("contact")
    private Long contact;

    @com.aliyun.core.annotation.NameInMap("contactGroup")
    private Long contactGroup;

    @com.aliyun.core.annotation.NameInMap("webhook")
    private Long webhook;

    private AlertTargetConflictCountsByType(Builder builder) {
        this.alertRobot = builder.alertRobot;
        this.contact = builder.contact;
        this.contactGroup = builder.contactGroup;
        this.webhook = builder.webhook;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictCountsByType create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertRobot
     */
    public Long getAlertRobot() {
        return this.alertRobot;
    }

    /**
     * @return contact
     */
    public Long getContact() {
        return this.contact;
    }

    /**
     * @return contactGroup
     */
    public Long getContactGroup() {
        return this.contactGroup;
    }

    /**
     * @return webhook
     */
    public Long getWebhook() {
        return this.webhook;
    }

    public static final class Builder {
        private Long alertRobot; 
        private Long contact; 
        private Long contactGroup; 
        private Long webhook; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictCountsByType model) {
            this.alertRobot = model.alertRobot;
            this.contact = model.contact;
            this.contactGroup = model.contactGroup;
            this.webhook = model.webhook;
        } 

        /**
         * <p>The number of conflicting objects of the ALERT_ROBOT type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder alertRobot(Long alertRobot) {
            this.alertRobot = alertRobot;
            return this;
        }

        /**
         * <p>The number of conflicting objects of the CONTACT type.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder contact(Long contact) {
            this.contact = contact;
            return this;
        }

        /**
         * <p>The number of conflicting objects of the CONTACT_GROUP type.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder contactGroup(Long contactGroup) {
            this.contactGroup = contactGroup;
            return this;
        }

        /**
         * <p>The number of conflicting objects of the WEBHOOK type.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder webhook(Long webhook) {
            this.webhook = webhook;
            return this;
        }

        public AlertTargetConflictCountsByType build() {
            return new AlertTargetConflictCountsByType(this);
        } 

    } 

}
