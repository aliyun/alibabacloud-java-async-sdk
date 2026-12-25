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
 * {@link SyncNotifyTargetFromV1ManuallyResponseBody} extends {@link TeaModel}
 *
 * <p>SyncNotifyTargetFromV1ManuallyResponseBody</p>
 */
public class SyncNotifyTargetFromV1ManuallyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private SyncNotifyTargetFromV1ManuallyResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SyncNotifyTargetFromV1ManuallyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SyncNotifyTargetFromV1ManuallyResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The synchronization results of notification recipients, including the merge results and conflict records for contacts, contact groups, custom webhooks, notification robots, and duty schedules.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>A6F2C4D1-9A13-4D23-8B67-1A2B3C4D5E6F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SyncNotifyTargetFromV1ManuallyResponseBody build() {
            return new SyncNotifyTargetFromV1ManuallyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SyncNotifyTargetFromV1ManuallyResponseBody} extends {@link TeaModel}
     *
     * <p>SyncNotifyTargetFromV1ManuallyResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("conflictContactGroups")
        private java.util.Map<String, java.util.List<MergeContactGroup>> conflictContactGroups;

        @com.aliyun.core.annotation.NameInMap("conflictContacts")
        private java.util.Map<String, java.util.List<MergeContact>> conflictContacts;

        @com.aliyun.core.annotation.NameInMap("conflictDuties")
        private java.util.Map<String, java.util.List<MergeOncallSchedule>> conflictDuties;

        @com.aliyun.core.annotation.NameInMap("conflictRobots")
        private java.util.Map<String, java.util.List<MergeRobot>> conflictRobots;

        @com.aliyun.core.annotation.NameInMap("conflictWebhooks")
        private java.util.Map<String, java.util.List<MergeWebhook>> conflictWebhooks;

        @com.aliyun.core.annotation.NameInMap("mergedContactGroups")
        private java.util.List<MergeContactGroup> mergedContactGroups;

        @com.aliyun.core.annotation.NameInMap("mergedContacts")
        private java.util.List<MergeContact> mergedContacts;

        @com.aliyun.core.annotation.NameInMap("mergedDuties")
        private java.util.List<MergeOncallSchedule> mergedDuties;

        @com.aliyun.core.annotation.NameInMap("mergedRobots")
        private java.util.List<MergeRobot> mergedRobots;

        @com.aliyun.core.annotation.NameInMap("mergedWebhooks")
        private java.util.List<MergeWebhook> mergedWebhooks;

        private Data(Builder builder) {
            this.conflictContactGroups = builder.conflictContactGroups;
            this.conflictContacts = builder.conflictContacts;
            this.conflictDuties = builder.conflictDuties;
            this.conflictRobots = builder.conflictRobots;
            this.conflictWebhooks = builder.conflictWebhooks;
            this.mergedContactGroups = builder.mergedContactGroups;
            this.mergedContacts = builder.mergedContacts;
            this.mergedDuties = builder.mergedDuties;
            this.mergedRobots = builder.mergedRobots;
            this.mergedWebhooks = builder.mergedWebhooks;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return conflictContactGroups
         */
        public java.util.Map<String, java.util.List<MergeContactGroup>> getConflictContactGroups() {
            return this.conflictContactGroups;
        }

        /**
         * @return conflictContacts
         */
        public java.util.Map<String, java.util.List<MergeContact>> getConflictContacts() {
            return this.conflictContacts;
        }

        /**
         * @return conflictDuties
         */
        public java.util.Map<String, java.util.List<MergeOncallSchedule>> getConflictDuties() {
            return this.conflictDuties;
        }

        /**
         * @return conflictRobots
         */
        public java.util.Map<String, java.util.List<MergeRobot>> getConflictRobots() {
            return this.conflictRobots;
        }

        /**
         * @return conflictWebhooks
         */
        public java.util.Map<String, java.util.List<MergeWebhook>> getConflictWebhooks() {
            return this.conflictWebhooks;
        }

        /**
         * @return mergedContactGroups
         */
        public java.util.List<MergeContactGroup> getMergedContactGroups() {
            return this.mergedContactGroups;
        }

        /**
         * @return mergedContacts
         */
        public java.util.List<MergeContact> getMergedContacts() {
            return this.mergedContacts;
        }

        /**
         * @return mergedDuties
         */
        public java.util.List<MergeOncallSchedule> getMergedDuties() {
            return this.mergedDuties;
        }

        /**
         * @return mergedRobots
         */
        public java.util.List<MergeRobot> getMergedRobots() {
            return this.mergedRobots;
        }

        /**
         * @return mergedWebhooks
         */
        public java.util.List<MergeWebhook> getMergedWebhooks() {
            return this.mergedWebhooks;
        }

        public static final class Builder {
            private java.util.Map<String, java.util.List<MergeContactGroup>> conflictContactGroups; 
            private java.util.Map<String, java.util.List<MergeContact>> conflictContacts; 
            private java.util.Map<String, java.util.List<MergeOncallSchedule>> conflictDuties; 
            private java.util.Map<String, java.util.List<MergeRobot>> conflictRobots; 
            private java.util.Map<String, java.util.List<MergeWebhook>> conflictWebhooks; 
            private java.util.List<MergeContactGroup> mergedContactGroups; 
            private java.util.List<MergeContact> mergedContacts; 
            private java.util.List<MergeOncallSchedule> mergedDuties; 
            private java.util.List<MergeRobot> mergedRobots; 
            private java.util.List<MergeWebhook> mergedWebhooks; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.conflictContactGroups = model.conflictContactGroups;
                this.conflictContacts = model.conflictContacts;
                this.conflictDuties = model.conflictDuties;
                this.conflictRobots = model.conflictRobots;
                this.conflictWebhooks = model.conflictWebhooks;
                this.mergedContactGroups = model.mergedContactGroups;
                this.mergedContacts = model.mergedContacts;
                this.mergedDuties = model.mergedDuties;
                this.mergedRobots = model.mergedRobots;
                this.mergedWebhooks = model.mergedWebhooks;
            } 

            /**
             * <p>The contact group conflicts detected during this synchronization. The key is the contact group identifier <code>identifier</code>, and the value is the list of conflict records for the identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;group1&quot;:[{&quot;identifier&quot;:&quot;group1&quot;,&quot;name&quot;:&quot;O&amp;M contact group&quot;,&quot;source&quot;:&quot;OBS&quot;},{&quot;identifier&quot;:&quot;group1&quot;,&quot;name&quot;:&quot;group1&quot;,&quot;source&quot;:&quot;CMS&quot;}]}</p>
             */
            public Builder conflictContactGroups(java.util.Map<String, java.util.List<MergeContactGroup>> conflictContactGroups) {
                this.conflictContactGroups = conflictContactGroups;
                return this;
            }

            /**
             * <p>The contact conflicts detected during this synchronization. The key is the contact identifier <code>identifier</code>, and the value is the list of conflict records for the identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;contact1&quot;:[{&quot;identifier&quot;:&quot;contact1&quot;,&quot;name&quot;:&quot;John ARMS&quot;,&quot;source&quot;:&quot;ARMS&quot;},{&quot;identifier&quot;:&quot;contact1&quot;,&quot;name&quot;:&quot;John SLS&quot;,&quot;source&quot;:&quot;SLS&quot;}]}</p>
             */
            public Builder conflictContacts(java.util.Map<String, java.util.List<MergeContact>> conflictContacts) {
                this.conflictContacts = conflictContacts;
                return this;
            }

            /**
             * <p>The identifier conflicts of duty schedules. The key is the duty schedule identifier <code>identifier</code>, and the value is the list of source schedules that share the same identifier with existing schedules in CloudMonitor 2.0.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ops-oncall&quot;:[{&quot;identifier&quot;:&quot;ops-oncall&quot;,&quot;name&quot;:&quot;ops-oncall&quot;,&quot;source&quot;:&quot;CMS&quot;}]}</p>
             */
            public Builder conflictDuties(java.util.Map<String, java.util.List<MergeOncallSchedule>> conflictDuties) {
                this.conflictDuties = conflictDuties;
                return this;
            }

            /**
             * <p>The notification robot conflicts detected during this synchronization. The key is the configuration identifier <code>identifier</code>, and the value is the list of conflict-related records for the identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;robot-demo-1&quot;:[{&quot;identifier&quot;:&quot;robot-demo-1&quot;,&quot;name&quot;:&quot;Cloud monitoring alert robot&quot;,&quot;source&quot;:&quot;OBS&quot;},{&quot;identifier&quot;:&quot;robot-demo-1&quot;,&quot;name&quot;:&quot;ARMS alert robot&quot;,&quot;source&quot;:&quot;ARMS&quot;}]}</p>
             */
            public Builder conflictRobots(java.util.Map<String, java.util.List<MergeRobot>> conflictRobots) {
                this.conflictRobots = conflictRobots;
                return this;
            }

            /**
             * <p>The custom webhook conflicts detected during this synchronization. The key is the configuration identifier <code>identifier</code>, and the value is the list of conflict-related records for the identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;webhook1&quot;:[{&quot;identifier&quot;:&quot;webhook1&quot;,&quot;name&quot;:&quot;Cloud monitoring alert callback&quot;,&quot;source&quot;:&quot;OBS&quot;},{&quot;identifier&quot;:&quot;webhook1&quot;,&quot;name&quot;:&quot;ARMS alert callback&quot;,&quot;source&quot;:&quot;ARMS&quot;}]}</p>
             */
            public Builder conflictWebhooks(java.util.Map<String, java.util.List<MergeWebhook>> conflictWebhooks) {
                this.conflictWebhooks = conflictWebhooks;
                return this;
            }

            /**
             * <p>The list of contact groups merged into CloudMonitor 2.0 during this synchronization.</p>
             */
            public Builder mergedContactGroups(java.util.List<MergeContactGroup> mergedContactGroups) {
                this.mergedContactGroups = mergedContactGroups;
                return this;
            }

            /**
             * <p>The list of contacts merged into CloudMonitor 2.0 during this synchronization.</p>
             */
            public Builder mergedContacts(java.util.List<MergeContact> mergedContacts) {
                this.mergedContacts = mergedContacts;
                return this;
            }

            /**
             * <p>The list of duty schedules generated for CloudMonitor 2.0 during this synchronization.</p>
             */
            public Builder mergedDuties(java.util.List<MergeOncallSchedule> mergedDuties) {
                this.mergedDuties = mergedDuties;
                return this;
            }

            /**
             * <p>The list of notification robots merged into CloudMonitor 2.0 during this synchronization.</p>
             */
            public Builder mergedRobots(java.util.List<MergeRobot> mergedRobots) {
                this.mergedRobots = mergedRobots;
                return this;
            }

            /**
             * <p>The list of custom webhooks merged into CloudMonitor 2.0 during this synchronization.</p>
             */
            public Builder mergedWebhooks(java.util.List<MergeWebhook> mergedWebhooks) {
                this.mergedWebhooks = mergedWebhooks;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
