// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.push20261118.models;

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
 * {@link PushTask} extends {@link TeaModel}
 *
 * <p>PushTask</p>
 */
public class PushTask extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Action")
    private String action;

    @com.aliyun.core.annotation.NameInMap("Message")
    private Message message;

    @com.aliyun.core.annotation.NameInMap("Notification")
    private Notification notification;

    @com.aliyun.core.annotation.NameInMap("Options")
    private Options options;

    @com.aliyun.core.annotation.NameInMap("Target")
    private Target target;

    private PushTask(Builder builder) {
        this.action = builder.action;
        this.message = builder.message;
        this.notification = builder.notification;
        this.options = builder.options;
        this.target = builder.target;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PushTask create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return action
     */
    public String getAction() {
        return this.action;
    }

    /**
     * @return message
     */
    public Message getMessage() {
        return this.message;
    }

    /**
     * @return notification
     */
    public Notification getNotification() {
        return this.notification;
    }

    /**
     * @return options
     */
    public Options getOptions() {
        return this.options;
    }

    /**
     * @return target
     */
    public Target getTarget() {
        return this.target;
    }

    public static final class Builder {
        private String action; 
        private Message message; 
        private Notification notification; 
        private Options options; 
        private Target target; 

        private Builder() {
        } 

        private Builder(PushTask model) {
            this.action = model.action;
            this.message = model.message;
            this.notification = model.notification;
            this.options = model.options;
            this.target = model.target;
        } 

        /**
         * <p>推送任务的执行方式。取值：PUSH_IMMEDIATELY（立即推送）、SCHEDULED_PUSH（定时推送）、CREATE_CONTINUOUS_PUSH（创建持续推送任务）、CONTINUOUS_PUSH（持续推送追加目标）。</p>
         * 
         * <strong>example:</strong>
         * <p>PUSH_IMMEDIATELY</p>
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * <p>应用内透传消息配置，送达终端后由客户端 SDK 回调应用逻辑，系统不自动弹出通知栏。</p>
         */
        public Builder message(Message message) {
            this.message = message;
            return this;
        }

        /**
         * <p>系统通知栏展示文案及 iOS、Android 各平台扩展参数。</p>
         */
        public Builder notification(Notification notification) {
            this.notification = notification;
            return this;
        }

        /**
         * <p>推送通道范围、定时与过期时间及批次号配置。</p>
         */
        public Builder options(Options options) {
            this.options = options;
            return this;
        }

        /**
         * <p>推送目标设备或人群的筛选条件。</p>
         */
        public Builder target(Target target) {
            this.target = target;
            return this;
        }

        public PushTask build() {
            return new PushTask(this);
        } 

    } 

    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Message extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Body")
        private String body;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private Message(Builder builder) {
            this.body = builder.body;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Message create() {
            return builder().build();
        }

        /**
         * @return body
         */
        public String getBody() {
            return this.body;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String body; 
            private String title; 

            private Builder() {
            } 

            private Builder(Message model) {
                this.body = model.body;
                this.title = model.title;
            } 

            /**
             * <p>应用内透传消息的正文或自定义业务 JSON 字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;orderId&quot;:&quot;202612010001&quot;}</p>
             */
            public Builder body(String body) {
                this.body = body;
                return this;
            }

            /**
             * <p>应用内透传消息的标题文本。</p>
             * 
             * <strong>example:</strong>
             * <p>订单状态变更</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Message build() {
                return new Message(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Accs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomStyle")
        private Integer customStyle;

        @com.aliyun.core.annotation.NameInMap("NotifyType")
        private String notifyType;

        @com.aliyun.core.annotation.NameInMap("OpenActivity")
        private String openActivity;

        @com.aliyun.core.annotation.NameInMap("OpenType")
        private String openType;

        @com.aliyun.core.annotation.NameInMap("OpenUrl")
        private String openUrl;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("ThreadId")
        private String threadId;

        private Accs(Builder builder) {
            this.customStyle = builder.customStyle;
            this.notifyType = builder.notifyType;
            this.openActivity = builder.openActivity;
            this.openType = builder.openType;
            this.openUrl = builder.openUrl;
            this.priority = builder.priority;
            this.threadId = builder.threadId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Accs create() {
            return builder().build();
        }

        /**
         * @return customStyle
         */
        public Integer getCustomStyle() {
            return this.customStyle;
        }

        /**
         * @return notifyType
         */
        public String getNotifyType() {
            return this.notifyType;
        }

        /**
         * @return openActivity
         */
        public String getOpenActivity() {
            return this.openActivity;
        }

        /**
         * @return openType
         */
        public String getOpenType() {
            return this.openType;
        }

        /**
         * @return openUrl
         */
        public String getOpenUrl() {
            return this.openUrl;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return threadId
         */
        public String getThreadId() {
            return this.threadId;
        }

        public static final class Builder {
            private Integer customStyle; 
            private String notifyType; 
            private String openActivity; 
            private String openType; 
            private String openUrl; 
            private Integer priority; 
            private String threadId; 

            private Builder() {
            } 

            private Builder(Accs model) {
                this.customStyle = model.customStyle;
                this.notifyType = model.notifyType;
                this.openActivity = model.openActivity;
                this.openType = model.openType;
                this.openUrl = model.openUrl;
                this.priority = model.priority;
                this.threadId = model.threadId;
            } 

            /**
             * <p>客户端 SDK 本地注册的自定义通知栏布局编号。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder customStyle(Integer customStyle) {
                this.customStyle = customStyle;
                return this;
            }

            /**
             * <p>通知到达时的设备提醒方式：VIBRATE（震动）、SOUND（铃声）、BOTH（震动加铃声）、NONE（静音）。</p>
             * 
             * <strong>example:</strong>
             * <p>BOTH</p>
             */
            public Builder notifyType(String notifyType) {
                this.notifyType = notifyType;
                return this;
            }

            /**
             * <p>当 OpenType 为 ACTIVITY 时拉起的客户端完整 Activity 类名。</p>
             * 
             * <strong>example:</strong>
             * <p>com.example.app.DetailActivity</p>
             */
            public Builder openActivity(String openActivity) {
                this.openActivity = openActivity;
                return this;
            }

            /**
             * <p>点击通知后的打开方式：APPLICATION（打开应用）、ACTIVITY（打开页面）、URL（打开链接）、NONE（无动作）。</p>
             * 
             * <strong>example:</strong>
             * <p>APPLICATION</p>
             */
            public Builder openType(String openType) {
                this.openType = openType;
                return this;
            }

            /**
             * <p>当 OpenType 为 URL 时跳转的 HTTP 或 HTTPS 网页地址。</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/detail">https://example.com/detail</a></p>
             */
            public Builder openUrl(String openUrl) {
                this.openUrl = openUrl;
                return this;
            }

            /**
             * <p>Android 通知优先级，取值范围 -2 至 2。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>客户端通知按会话聚合分组的标识。</p>
             * 
             * <strong>example:</strong>
             * <p>thread_1001</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            public Accs build() {
                return new Accs(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Honor extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Importance")
        private Integer importance;

        private Honor(Builder builder) {
            this.importance = builder.importance;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Honor create() {
            return builder().build();
        }

        /**
         * @return importance
         */
        public Integer getImportance() {
            return this.importance;
        }

        public static final class Builder {
            private Integer importance; 

            private Builder() {
            } 

            private Builder(Honor model) {
                this.importance = model.importance;
            } 

            /**
             * <p>荣耀通知重要度分类：0（资讯营销类）、1（服务与通讯类）。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder importance(Integer importance) {
                this.importance = importance;
                return this;
            }

            public Honor build() {
                return new Honor(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Huawei extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BusinessType")
        private Integer businessType;

        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("Importance")
        private Integer importance;

        @com.aliyun.core.annotation.NameInMap("LiveNotificationPayload")
        private String liveNotificationPayload;

        @com.aliyun.core.annotation.NameInMap("ReceiptId")
        private String receiptId;

        @com.aliyun.core.annotation.NameInMap("Urgency")
        private String urgency;

        private Huawei(Builder builder) {
            this.businessType = builder.businessType;
            this.category = builder.category;
            this.importance = builder.importance;
            this.liveNotificationPayload = builder.liveNotificationPayload;
            this.receiptId = builder.receiptId;
            this.urgency = builder.urgency;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Huawei create() {
            return builder().build();
        }

        /**
         * @return businessType
         */
        public Integer getBusinessType() {
            return this.businessType;
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return importance
         */
        public Integer getImportance() {
            return this.importance;
        }

        /**
         * @return liveNotificationPayload
         */
        public String getLiveNotificationPayload() {
            return this.liveNotificationPayload;
        }

        /**
         * @return receiptId
         */
        public String getReceiptId() {
            return this.receiptId;
        }

        /**
         * @return urgency
         */
        public String getUrgency() {
            return this.urgency;
        }

        public static final class Builder {
            private Integer businessType; 
            private String category; 
            private Integer importance; 
            private String liveNotificationPayload; 
            private String receiptId; 
            private String urgency; 

            private Builder() {
            } 

            private Builder(Huawei model) {
                this.businessType = model.businessType;
                this.category = model.category;
                this.importance = model.importance;
                this.liveNotificationPayload = model.liveNotificationPayload;
                this.receiptId = model.receiptId;
                this.urgency = model.urgency;
            } 

            /**
             * <p>华为通知业务形态：0（普通通知消息）、1（实况窗消息）。</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder businessType(Integer businessType) {
                this.businessType = businessType;
                return this;
            }

            /**
             * <p>华为推送特殊权益消息自分类标识，如 IM、VOIP、TRAVEL 等。</p>
             * 
             * <strong>example:</strong>
             * <p>IM</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>华为消息分类级别：0（资讯营销类）、1（服务与通讯类）。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder importance(Integer importance) {
                this.importance = importance;
                return this;
            }

            /**
             * <p>华为实况窗通知原始 JSON 字符串负载。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;event&quot;:&quot;DELIVERY&quot;,&quot;status&quot;:1}</p>
             */
            public Builder liveNotificationPayload(String liveNotificationPayload) {
                this.liveNotificationPayload = liveNotificationPayload;
                return this;
            }

            /**
             * <p>华为推送控制台配置的下行消息回执项目 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>hw_receipt_01</p>
             */
            public Builder receiptId(String receiptId) {
                this.receiptId = receiptId;
                return this;
            }

            /**
             * <p>华为通道投递紧急度级别，支持 HIGH 与 NORMAL。</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder urgency(String urgency) {
                this.urgency = urgency;
                return this;
            }

            public Huawei build() {
                return new Huawei(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Oppo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("DeleteIntentData")
        private String deleteIntentData;

        @com.aliyun.core.annotation.NameInMap("IntelligentIntent")
        private String intelligentIntent;

        @com.aliyun.core.annotation.NameInMap("NotifyLevel")
        private Long notifyLevel;

        @com.aliyun.core.annotation.NameInMap("PrivateContentParameters")
        private String privateContentParameters;

        @com.aliyun.core.annotation.NameInMap("PrivateMsgTemplateId")
        private String privateMsgTemplateId;

        @com.aliyun.core.annotation.NameInMap("PrivateTitleParameters")
        private String privateTitleParameters;

        private Oppo(Builder builder) {
            this.category = builder.category;
            this.deleteIntentData = builder.deleteIntentData;
            this.intelligentIntent = builder.intelligentIntent;
            this.notifyLevel = builder.notifyLevel;
            this.privateContentParameters = builder.privateContentParameters;
            this.privateMsgTemplateId = builder.privateMsgTemplateId;
            this.privateTitleParameters = builder.privateTitleParameters;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Oppo create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return deleteIntentData
         */
        public String getDeleteIntentData() {
            return this.deleteIntentData;
        }

        /**
         * @return intelligentIntent
         */
        public String getIntelligentIntent() {
            return this.intelligentIntent;
        }

        /**
         * @return notifyLevel
         */
        public Long getNotifyLevel() {
            return this.notifyLevel;
        }

        /**
         * @return privateContentParameters
         */
        public String getPrivateContentParameters() {
            return this.privateContentParameters;
        }

        /**
         * @return privateMsgTemplateId
         */
        public String getPrivateMsgTemplateId() {
            return this.privateMsgTemplateId;
        }

        /**
         * @return privateTitleParameters
         */
        public String getPrivateTitleParameters() {
            return this.privateTitleParameters;
        }

        public static final class Builder {
            private String category; 
            private String deleteIntentData; 
            private String intelligentIntent; 
            private Long notifyLevel; 
            private String privateContentParameters; 
            private String privateMsgTemplateId; 
            private String privateTitleParameters; 

            private Builder() {
            } 

            private Builder(Oppo model) {
                this.category = model.category;
                this.deleteIntentData = model.deleteIntentData;
                this.intelligentIntent = model.intelligentIntent;
                this.notifyLevel = model.notifyLevel;
                this.privateContentParameters = model.privateContentParameters;
                this.privateMsgTemplateId = model.privateMsgTemplateId;
                this.privateTitleParameters = model.privateTitleParameters;
            } 

            /**
             * <p>OPPO 通道消息分类标识，如 IM、ACCOUNT、ORDER、CONTENT 等。</p>
             * 
             * <strong>example:</strong>
             * <p>IM</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>移除或结束 OPPO 流体云卡片展示的数据 JSON 字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;orderId&quot;:&quot;202612010001&quot;}</p>
             */
            public Builder deleteIntentData(String deleteIntentData) {
                this.deleteIntentData = deleteIntentData;
                return this;
            }

            /**
             * <p>OPPO 流体云智能服务意图配置 JSON 字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;intent&quot;:&quot;ORDER_STATUS&quot;}</p>
             */
            public Builder intelligentIntent(String intelligentIntent) {
                this.intelligentIntent = intelligentIntent;
                return this;
            }

            /**
             * <p>OPPO 通知提醒方式等级：1（通知栏）、2（通知栏与锁屏）、16（横幅震动铃声强提醒）。</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder notifyLevel(Long notifyLevel) {
                this.notifyLevel = notifyLevel;
                return this;
            }

            /**
             * <p>OPPO 私信模板正文变量替换 JSON 对象字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;contentVar&quot;:&quot;包裹已派送&quot;}</p>
             */
            public Builder privateContentParameters(String privateContentParameters) {
                this.privateContentParameters = privateContentParameters;
                return this;
            }

            /**
             * <p>OPPO 开放平台申请通过的私信模板 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>oppo_tpl_1001</p>
             */
            public Builder privateMsgTemplateId(String privateMsgTemplateId) {
                this.privateMsgTemplateId = privateMsgTemplateId;
                return this;
            }

            /**
             * <p>OPPO 私信模板标题变量替换 JSON 对象字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;titleVar&quot;:&quot;提醒&quot;}</p>
             */
            public Builder privateTitleParameters(String privateTitleParameters) {
                this.privateTitleParameters = privateTitleParameters;
                return this;
            }

            public Oppo build() {
                return new Oppo(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class AndroidOptions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accs")
        private Accs accs;

        @com.aliyun.core.annotation.NameInMap("Honor")
        private Honor honor;

        @com.aliyun.core.annotation.NameInMap("Huawei")
        private Huawei huawei;

        @com.aliyun.core.annotation.NameInMap("Oppo")
        private Oppo oppo;

        private AndroidOptions(Builder builder) {
            this.accs = builder.accs;
            this.honor = builder.honor;
            this.huawei = builder.huawei;
            this.oppo = builder.oppo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AndroidOptions create() {
            return builder().build();
        }

        /**
         * @return accs
         */
        public Accs getAccs() {
            return this.accs;
        }

        /**
         * @return honor
         */
        public Honor getHonor() {
            return this.honor;
        }

        /**
         * @return huawei
         */
        public Huawei getHuawei() {
            return this.huawei;
        }

        /**
         * @return oppo
         */
        public Oppo getOppo() {
            return this.oppo;
        }

        public static final class Builder {
            private Accs accs; 
            private Honor honor; 
            private Huawei huawei; 
            private Oppo oppo; 

            private Builder() {
            } 

            private Builder(AndroidOptions model) {
                this.accs = model.accs;
                this.honor = model.honor;
                this.huawei = model.huawei;
                this.oppo = model.oppo;
            } 

            /**
             * <p>Android 自有长连通道在线下发通知时的点击行为与提醒参数。</p>
             */
            public Builder accs(Accs accs) {
                this.accs = accs;
                return this;
            }

            /**
             * <p>荣耀 Push 厂商通道专属分类配置。</p>
             */
            public Builder honor(Honor honor) {
                this.honor = honor;
                return this;
            }

            /**
             * <p>华为 HMS Push 厂商通道专属分类、回执与实况窗配置。</p>
             */
            public Builder huawei(Huawei huawei) {
                this.huawei = huawei;
                return this;
            }

            /**
             * <p>OPPO Push 厂商通道专属分类、私信模板与流体云配置。</p>
             */
            public Builder oppo(Oppo oppo) {
                this.oppo = oppo;
                return this;
            }

            public AndroidOptions build() {
                return new AndroidOptions(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Android extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BadgeActivity")
        private String badgeActivity;

        @com.aliyun.core.annotation.NameInMap("BadgeAddNum")
        private Integer badgeAddNum;

        @com.aliyun.core.annotation.NameInMap("BadgeSetNum")
        private Integer badgeSetNum;

        @com.aliyun.core.annotation.NameInMap("ChannelId")
        private String channelId;

        @com.aliyun.core.annotation.NameInMap("ExtParameters")
        private String extParameters;

        @com.aliyun.core.annotation.NameInMap("GroupId")
        private String groupId;

        @com.aliyun.core.annotation.NameInMap("ImageUrl")
        private String imageUrl;

        @com.aliyun.core.annotation.NameInMap("InboxContent")
        private java.util.List<String> inboxContent;

        @com.aliyun.core.annotation.NameInMap("Music")
        private String music;

        @com.aliyun.core.annotation.NameInMap("NotifyId")
        private Integer notifyId;

        @com.aliyun.core.annotation.NameInMap("Options")
        private AndroidOptions options;

        @com.aliyun.core.annotation.NameInMap("PictureUrl")
        private String pictureUrl;

        @com.aliyun.core.annotation.NameInMap("RenderStyle")
        private String renderStyle;

        @com.aliyun.core.annotation.NameInMap("TestMessage")
        private Boolean testMessage;

        @com.aliyun.core.annotation.NameInMap("VendorChannelActivity")
        private String vendorChannelActivity;

        private Android(Builder builder) {
            this.badgeActivity = builder.badgeActivity;
            this.badgeAddNum = builder.badgeAddNum;
            this.badgeSetNum = builder.badgeSetNum;
            this.channelId = builder.channelId;
            this.extParameters = builder.extParameters;
            this.groupId = builder.groupId;
            this.imageUrl = builder.imageUrl;
            this.inboxContent = builder.inboxContent;
            this.music = builder.music;
            this.notifyId = builder.notifyId;
            this.options = builder.options;
            this.pictureUrl = builder.pictureUrl;
            this.renderStyle = builder.renderStyle;
            this.testMessage = builder.testMessage;
            this.vendorChannelActivity = builder.vendorChannelActivity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Android create() {
            return builder().build();
        }

        /**
         * @return badgeActivity
         */
        public String getBadgeActivity() {
            return this.badgeActivity;
        }

        /**
         * @return badgeAddNum
         */
        public Integer getBadgeAddNum() {
            return this.badgeAddNum;
        }

        /**
         * @return badgeSetNum
         */
        public Integer getBadgeSetNum() {
            return this.badgeSetNum;
        }

        /**
         * @return channelId
         */
        public String getChannelId() {
            return this.channelId;
        }

        /**
         * @return extParameters
         */
        public String getExtParameters() {
            return this.extParameters;
        }

        /**
         * @return groupId
         */
        public String getGroupId() {
            return this.groupId;
        }

        /**
         * @return imageUrl
         */
        public String getImageUrl() {
            return this.imageUrl;
        }

        /**
         * @return inboxContent
         */
        public java.util.List<String> getInboxContent() {
            return this.inboxContent;
        }

        /**
         * @return music
         */
        public String getMusic() {
            return this.music;
        }

        /**
         * @return notifyId
         */
        public Integer getNotifyId() {
            return this.notifyId;
        }

        /**
         * @return options
         */
        public AndroidOptions getOptions() {
            return this.options;
        }

        /**
         * @return pictureUrl
         */
        public String getPictureUrl() {
            return this.pictureUrl;
        }

        /**
         * @return renderStyle
         */
        public String getRenderStyle() {
            return this.renderStyle;
        }

        /**
         * @return testMessage
         */
        public Boolean getTestMessage() {
            return this.testMessage;
        }

        /**
         * @return vendorChannelActivity
         */
        public String getVendorChannelActivity() {
            return this.vendorChannelActivity;
        }

        public static final class Builder {
            private String badgeActivity; 
            private Integer badgeAddNum; 
            private Integer badgeSetNum; 
            private String channelId; 
            private String extParameters; 
            private String groupId; 
            private String imageUrl; 
            private java.util.List<String> inboxContent; 
            private String music; 
            private Integer notifyId; 
            private AndroidOptions options; 
            private String pictureUrl; 
            private String renderStyle; 
            private Boolean testMessage; 
            private String vendorChannelActivity; 

            private Builder() {
            } 

            private Builder(Android model) {
                this.badgeActivity = model.badgeActivity;
                this.badgeAddNum = model.badgeAddNum;
                this.badgeSetNum = model.badgeSetNum;
                this.channelId = model.channelId;
                this.extParameters = model.extParameters;
                this.groupId = model.groupId;
                this.imageUrl = model.imageUrl;
                this.inboxContent = model.inboxContent;
                this.music = model.music;
                this.notifyId = model.notifyId;
                this.options = model.options;
                this.pictureUrl = model.pictureUrl;
                this.renderStyle = model.renderStyle;
                this.testMessage = model.testMessage;
                this.vendorChannelActivity = model.vendorChannelActivity;
            } 

            /**
             * <p>华为等厂商桌面更新应用角标时关联的应用主入口 Activity 类名。</p>
             * 
             * <strong>example:</strong>
             * <p>com.example.app.MainActivity</p>
             */
            public Builder badgeActivity(String badgeActivity) {
                this.badgeActivity = badgeActivity;
                return this;
            }

            /**
             * <p>在 Android 桌面应用图标当前角标数基础上累加的数值。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder badgeAddNum(Integer badgeAddNum) {
                this.badgeAddNum = badgeAddNum;
                return this;
            }

            /**
             * <p>直接设置 Android 桌面应用图标角标显示的数字。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder badgeSetNum(Integer badgeSetNum) {
                this.badgeSetNum = badgeSetNum;
                return this;
            }

            /**
             * <p>Android 8.0 及以上客户端注册的 NotificationChannel ID。</p>
             * 
             * <strong>example:</strong>
             * <p>default_channel</p>
             */
            public Builder channelId(String channelId) {
                this.channelId = channelId;
                return this;
            }

            /**
             * <p>随通知传递给 Android 客户端的自定义键值 JSON 对象字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;page&quot;:&quot;detail&quot;,&quot;id&quot;:&quot;1001&quot;}</p>
             */
            public Builder extParameters(String extParameters) {
                this.extParameters = extParameters;
                return this;
            }

            /**
             * <p>Android 通知栏归组展示的分组标识。</p>
             * 
             * <strong>example:</strong>
             * <p>group_order</p>
             */
            public Builder groupId(String groupId) {
                this.groupId = groupId;
                return this;
            }

            /**
             * <p>Android 通知栏右侧大图标（LargeIcon）的 HTTPS 地址。</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/thumb.png">https://example.com/thumb.png</a></p>
             */
            public Builder imageUrl(String imageUrl) {
                this.imageUrl = imageUrl;
                return this;
            }

            /**
             * <p>当 RenderStyle 为 MULTI_LINE 时通知栏逐行展示的文本列表。</p>
             */
            public Builder inboxContent(java.util.List<String> inboxContent) {
                this.inboxContent = inboxContent;
                return this;
            }

            /**
             * <p>Android 客户端 res/raw 目录下预置的自定义提示音资源名。</p>
             * 
             * <strong>example:</strong>
             * <p>notify_sound</p>
             */
            public Builder music(String music) {
                this.music = music;
                return this;
            }

            /**
             * <p>Android 客户端通知栏消息 ID，相同 ID 的新通知会覆盖旧通知。</p>
             * 
             * <strong>example:</strong>
             * <p>1001</p>
             */
            public Builder notifyId(Integer notifyId) {
                this.notifyId = notifyId;
                return this;
            }

            /**
             * <p>针对自有长连（Accs）及各 Android 厂商通道的高级差异化参数。</p>
             */
            public Builder options(AndroidOptions options) {
                this.options = options;
                return this;
            }

            /**
             * <p>当 RenderStyle 为 BIG_PICTURE 时展示的大图 HTTPS 地址。</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/banner.jpg">https://example.com/banner.jpg</a></p>
             */
            public Builder pictureUrl(String pictureUrl) {
                this.pictureUrl = pictureUrl;
                return this;
            }

            /**
             * <p>Android 通知栏渲染样式，支持 NORMAL、BIG_TEXT、BIG_PICTURE、MULTI_LINE。</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder renderStyle(String renderStyle) {
                this.renderStyle = renderStyle;
                return this;
            }

            /**
             * <p>是否将该通知标记为厂商通道测试消息。</p>
             */
            public Builder testMessage(Boolean testMessage) {
                this.testMessage = testMessage;
                return this;
            }

            /**
             * <p>Android 离线厂商通道点击通知时唤起的客户端 Activity 完整类名。</p>
             * 
             * <strong>example:</strong>
             * <p>com.example.app.PopupPushActivity</p>
             */
            public Builder vendorChannelActivity(String vendorChannelActivity) {
                this.vendorChannelActivity = vendorChannelActivity;
                return this;
            }

            public Android build() {
                return new Android(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class LiveActivity extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Attributes")
        private String attributes;

        @com.aliyun.core.annotation.NameInMap("AttributesType")
        private String attributesType;

        @com.aliyun.core.annotation.NameInMap("ContentState")
        private String contentState;

        @com.aliyun.core.annotation.NameInMap("DismissalDate")
        private Long dismissalDate;

        @com.aliyun.core.annotation.NameInMap("Event")
        private String event;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("StaleDate")
        private Long staleDate;

        private LiveActivity(Builder builder) {
            this.attributes = builder.attributes;
            this.attributesType = builder.attributesType;
            this.contentState = builder.contentState;
            this.dismissalDate = builder.dismissalDate;
            this.event = builder.event;
            this.id = builder.id;
            this.staleDate = builder.staleDate;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LiveActivity create() {
            return builder().build();
        }

        /**
         * @return attributes
         */
        public String getAttributes() {
            return this.attributes;
        }

        /**
         * @return attributesType
         */
        public String getAttributesType() {
            return this.attributesType;
        }

        /**
         * @return contentState
         */
        public String getContentState() {
            return this.contentState;
        }

        /**
         * @return dismissalDate
         */
        public Long getDismissalDate() {
            return this.dismissalDate;
        }

        /**
         * @return event
         */
        public String getEvent() {
            return this.event;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return staleDate
         */
        public Long getStaleDate() {
            return this.staleDate;
        }

        public static final class Builder {
            private String attributes; 
            private String attributesType; 
            private String contentState; 
            private Long dismissalDate; 
            private String event; 
            private String id; 
            private Long staleDate; 

            private Builder() {
            } 

            private Builder(LiveActivity model) {
                this.attributes = model.attributes;
                this.attributesType = model.attributesType;
                this.contentState = model.contentState;
                this.dismissalDate = model.dismissalDate;
                this.event = model.event;
                this.id = model.id;
                this.staleDate = model.staleDate;
            } 

            /**
             * <p>创建实时活动（start）时传入的静态属性 JSON 对象字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;merchantName&quot;:&quot;EMAS Store&quot;}</p>
             */
            public Builder attributes(String attributes) {
                this.attributes = attributes;
                return this;
            }

            /**
             * <p>客户端定义的 ActivityAttributes 结构体名称，创建实时活动（start）时使用。</p>
             * 
             * <strong>example:</strong>
             * <p>OrderDeliveryAttributes</p>
             */
            public Builder attributesType(String attributesType) {
                this.attributesType = attributesType;
                return this;
            }

            /**
             * <p>更新或结束实时活动时的动态状态（content-state）JSON 对象字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;status&quot;:&quot;DELIVERING&quot;,&quot;etaMinutes&quot;:15}</p>
             */
            public Builder contentState(String contentState) {
                this.contentState = contentState;
                return this;
            }

            /**
             * <p>结束实时活动后从锁屏界面自动移除的 Unix 秒级时间戳。</p>
             * 
             * <strong>example:</strong>
             * <p>1796198400</p>
             */
            public Builder dismissalDate(Long dismissalDate) {
                this.dismissalDate = dismissalDate;
                return this;
            }

            /**
             * <p>实时活动生命周期事件类型，支持 start（创建）、update（更新）、end（结束）。</p>
             * 
             * <strong>example:</strong>
             * <p>update</p>
             */
            public Builder event(String event) {
                this.event = event;
                return this;
            }

            /**
             * <p>标识单个实时活动实例的业务唯一 ID。</p>
             * 
             * <strong>example:</strong>
             * <p>la_order_1001</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>标记当前实时活动状态已陈旧的 Unix 秒级时间戳。</p>
             * 
             * <strong>example:</strong>
             * <p>1796194800</p>
             */
            public Builder staleDate(Long staleDate) {
                this.staleDate = staleDate;
                return this;
            }

            public LiveActivity build() {
                return new LiveActivity(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Ios extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApnsEnv")
        private String apnsEnv;

        @com.aliyun.core.annotation.NameInMap("Badge")
        private Integer badge;

        @com.aliyun.core.annotation.NameInMap("BadgeAutoIncrement")
        private Boolean badgeAutoIncrement;

        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("CollapseId")
        private String collapseId;

        @com.aliyun.core.annotation.NameInMap("ExtParameters")
        private String extParameters;

        @com.aliyun.core.annotation.NameInMap("InterruptionLevel")
        private String interruptionLevel;

        @com.aliyun.core.annotation.NameInMap("LiveActivity")
        private LiveActivity liveActivity;

        @com.aliyun.core.annotation.NameInMap("Music")
        private String music;

        @com.aliyun.core.annotation.NameInMap("Mutable")
        private Boolean mutable;

        @com.aliyun.core.annotation.NameInMap("RelevanceScore")
        private Double relevanceScore;

        @com.aliyun.core.annotation.NameInMap("Silent")
        private Boolean silent;

        @com.aliyun.core.annotation.NameInMap("Subtitle")
        private String subtitle;

        @com.aliyun.core.annotation.NameInMap("ThreadId")
        private String threadId;

        private Ios(Builder builder) {
            this.apnsEnv = builder.apnsEnv;
            this.badge = builder.badge;
            this.badgeAutoIncrement = builder.badgeAutoIncrement;
            this.category = builder.category;
            this.collapseId = builder.collapseId;
            this.extParameters = builder.extParameters;
            this.interruptionLevel = builder.interruptionLevel;
            this.liveActivity = builder.liveActivity;
            this.music = builder.music;
            this.mutable = builder.mutable;
            this.relevanceScore = builder.relevanceScore;
            this.silent = builder.silent;
            this.subtitle = builder.subtitle;
            this.threadId = builder.threadId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ios create() {
            return builder().build();
        }

        /**
         * @return apnsEnv
         */
        public String getApnsEnv() {
            return this.apnsEnv;
        }

        /**
         * @return badge
         */
        public Integer getBadge() {
            return this.badge;
        }

        /**
         * @return badgeAutoIncrement
         */
        public Boolean getBadgeAutoIncrement() {
            return this.badgeAutoIncrement;
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return collapseId
         */
        public String getCollapseId() {
            return this.collapseId;
        }

        /**
         * @return extParameters
         */
        public String getExtParameters() {
            return this.extParameters;
        }

        /**
         * @return interruptionLevel
         */
        public String getInterruptionLevel() {
            return this.interruptionLevel;
        }

        /**
         * @return liveActivity
         */
        public LiveActivity getLiveActivity() {
            return this.liveActivity;
        }

        /**
         * @return music
         */
        public String getMusic() {
            return this.music;
        }

        /**
         * @return mutable
         */
        public Boolean getMutable() {
            return this.mutable;
        }

        /**
         * @return relevanceScore
         */
        public Double getRelevanceScore() {
            return this.relevanceScore;
        }

        /**
         * @return silent
         */
        public Boolean getSilent() {
            return this.silent;
        }

        /**
         * @return subtitle
         */
        public String getSubtitle() {
            return this.subtitle;
        }

        /**
         * @return threadId
         */
        public String getThreadId() {
            return this.threadId;
        }

        public static final class Builder {
            private String apnsEnv; 
            private Integer badge; 
            private Boolean badgeAutoIncrement; 
            private String category; 
            private String collapseId; 
            private String extParameters; 
            private String interruptionLevel; 
            private LiveActivity liveActivity; 
            private String music; 
            private Boolean mutable; 
            private Double relevanceScore; 
            private Boolean silent; 
            private String subtitle; 
            private String threadId; 

            private Builder() {
            } 

            private Builder(Ios model) {
                this.apnsEnv = model.apnsEnv;
                this.badge = model.badge;
                this.badgeAutoIncrement = model.badgeAutoIncrement;
                this.category = model.category;
                this.collapseId = model.collapseId;
                this.extParameters = model.extParameters;
                this.interruptionLevel = model.interruptionLevel;
                this.liveActivity = model.liveActivity;
                this.music = model.music;
                this.mutable = model.mutable;
                this.relevanceScore = model.relevanceScore;
                this.silent = model.silent;
                this.subtitle = model.subtitle;
                this.threadId = model.threadId;
            } 

            /**
             * <p>iOS 推送目标环境，支持 PRODUCT（生产环境）与 DEV（沙箱开发环境）。</p>
             * 
             * <strong>example:</strong>
             * <p>PRODUCT</p>
             */
            public Builder apnsEnv(String apnsEnv) {
                this.apnsEnv = apnsEnv;
                return this;
            }

            /**
             * <p>设置 iOS 应用图标右上角显示的固定角标数值，0 表示清除角标。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder badge(Integer badge) {
                this.badge = badge;
                return this;
            }

            /**
             * <p>是否由服务端自动对该设备的角标计数加 1。</p>
             */
            public Builder badgeAutoIncrement(Boolean badgeAutoIncrement) {
                this.badgeAutoIncrement = badgeAutoIncrement;
                return this;
            }

            /**
             * <p>关联客户端注册的 UNNotificationCategory 标识，用于展示快捷交互按钮。</p>
             * 
             * <strong>example:</strong>
             * <p>ORDER_CATEGORY</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>对应 APNs apns-collapse-id 请求头，相同标识的新通知会替换通知栏中的旧通知。</p>
             * 
             * <strong>example:</strong>
             * <p>collapse_order_1001</p>
             */
            public Builder collapseId(String collapseId) {
                this.collapseId = collapseId;
                return this;
            }

            /**
             * <p>随 APNs 载荷下发给客户端的自定义键值对，格式为 JSON 对象字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;route&quot;:&quot;/order/1001&quot;}</p>
             */
            public Builder extParameters(String extParameters) {
                this.extParameters = extParameters;
                return this;
            }

            /**
             * <p>iOS 15 及以上通知中断级别，支持 passive、active、time-sensitive、critical。</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder interruptionLevel(String interruptionLevel) {
                this.interruptionLevel = interruptionLevel;
                return this;
            }

            /**
             * <p>iOS 锁屏与灵动岛实时活动（Live Activity）推送配置。</p>
             */
            public Builder liveActivity(LiveActivity liveActivity) {
                this.liveActivity = liveActivity;
                return this;
            }

            /**
             * <p>iOS 通知到达时播放的提示音文件名，默认系统提示音填 default。</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder music(String music) {
                this.music = music;
                return this;
            }

            /**
             * <p>是否开启 Notification Service Extension（mutable-content=1）以支持客户端富媒体处理。</p>
             */
            public Builder mutable(Boolean mutable) {
                this.mutable = mutable;
                return this;
            }

            /**
             * <p>iOS 15 及以上通知摘要排序权重评分，取值范围 0.0 至 1.0。</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder relevanceScore(Double relevanceScore) {
                this.relevanceScore = relevanceScore;
                return this;
            }

            /**
             * <p>是否发送 APNs 静默后台通知（content-available=1）。</p>
             */
            public Builder silent(Boolean silent) {
                this.silent = silent;
                return this;
            }

            /**
             * <p>iOS 通知栏标题下方展示的副标题文本。</p>
             * 
             * <strong>example:</strong>
             * <p>物流动态</p>
             */
            public Builder subtitle(String subtitle) {
                this.subtitle = subtitle;
                return this;
            }

            /**
             * <p>iOS 通知中心按会话聚合分组展示的 thread-id。</p>
             * 
             * <strong>example:</strong>
             * <p>thread_chat_1001</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            public Ios build() {
                return new Ios(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Notification extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Android")
        private Android android;

        @com.aliyun.core.annotation.NameInMap("Body")
        private String body;

        @com.aliyun.core.annotation.NameInMap("Ios")
        private Ios ios;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private Notification(Builder builder) {
            this.android = builder.android;
            this.body = builder.body;
            this.ios = builder.ios;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Notification create() {
            return builder().build();
        }

        /**
         * @return android
         */
        public Android getAndroid() {
            return this.android;
        }

        /**
         * @return body
         */
        public String getBody() {
            return this.body;
        }

        /**
         * @return ios
         */
        public Ios getIos() {
            return this.ios;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private Android android; 
            private String body; 
            private Ios ios; 
            private String title; 

            private Builder() {
            } 

            private Builder(Notification model) {
                this.android = model.android;
                this.body = model.body;
                this.ios = model.ios;
                this.title = model.title;
            } 

            /**
             * <p>Android 平台通知栏展示样式、角标及各通道行为配置。</p>
             */
            public Builder android(Android android) {
                this.android = android;
                return this;
            }

            /**
             * <p>客户端系统通知栏展示的正文内容。</p>
             * 
             * <strong>example:</strong>
             * <p>您有一条新的系统通知，请点击查看。</p>
             */
            public Builder body(String body) {
                this.body = body;
                return this;
            }

            /**
             * <p>iOS 平台（APNs）通知栏样式、角标、静默推送与实时活动配置。</p>
             */
            public Builder ios(Ios ios) {
                this.ios = ios;
                return this;
            }

            /**
             * <p>客户端系统通知栏展示的主标题。</p>
             * 
             * <strong>example:</strong>
             * <p>新消息提醒</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Notification build() {
                return new Notification(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Options extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private String expireTime;

        @com.aliyun.core.annotation.NameInMap("JobKey")
        private String jobKey;

        @com.aliyun.core.annotation.NameInMap("MessageId")
        private Long messageId;

        @com.aliyun.core.annotation.NameInMap("PushTime")
        private String pushTime;

        @com.aliyun.core.annotation.NameInMap("Trim")
        private Boolean trim;

        @com.aliyun.core.annotation.NameInMap("UseChannels")
        private String useChannels;

        private Options(Builder builder) {
            this.expireTime = builder.expireTime;
            this.jobKey = builder.jobKey;
            this.messageId = builder.messageId;
            this.pushTime = builder.pushTime;
            this.trim = builder.trim;
            this.useChannels = builder.useChannels;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Options create() {
            return builder().build();
        }

        /**
         * @return expireTime
         */
        public String getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return jobKey
         */
        public String getJobKey() {
            return this.jobKey;
        }

        /**
         * @return messageId
         */
        public Long getMessageId() {
            return this.messageId;
        }

        /**
         * @return pushTime
         */
        public String getPushTime() {
            return this.pushTime;
        }

        /**
         * @return trim
         */
        public Boolean getTrim() {
            return this.trim;
        }

        /**
         * @return useChannels
         */
        public String getUseChannels() {
            return this.useChannels;
        }

        public static final class Builder {
            private String expireTime; 
            private String jobKey; 
            private Long messageId; 
            private String pushTime; 
            private Boolean trim; 
            private String useChannels; 

            private Builder() {
            } 

            private Builder(Options model) {
                this.expireTime = model.expireTime;
                this.jobKey = model.jobKey;
                this.messageId = model.messageId;
                this.pushTime = model.pushTime;
                this.trim = model.trim;
                this.useChannels = model.useChannels;
            } 

            /**
             * <p>推送任务与离线缓存消息的绝对过期时间，支持 UTC ISO-8601 时间格式或毫秒时间戳字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-04T12:00:00Z</p>
             */
            public Builder expireTime(String expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>调用方自定义的业务任务批次追踪标识。</p>
             * 
             * <strong>example:</strong>
             * <p>promo_20261201_01</p>
             */
            public Builder jobKey(String jobKey) {
                this.jobKey = jobKey;
                return this;
            }

            /**
             * <p>可选的自定义正整数消息标识，未指定时由服务端自动生成。</p>
             * 
             * <strong>example:</strong>
             * <p>500001</p>
             */
            public Builder messageId(Long messageId) {
                this.messageId = messageId;
                return this;
            }

            /**
             * <p>定时推送任务的计划触发时间，支持 UTC ISO-8601 时间格式或毫秒时间戳字符串。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T12:00:00Z</p>
             */
            public Builder pushTime(String pushTime) {
                this.pushTime = pushTime;
                return this;
            }

            /**
             * <p>当通知内容超出厂商或 APNs 字节上限时是否自动截断正文。</p>
             */
            public Builder trim(Boolean trim) {
                this.trim = trim;
                return this;
            }

            /**
             * <p>限定允许使用的推送通道，多个通道以英文逗号分隔，如 FCM,HUAWEI,APNS,LINK。</p>
             * 
             * <strong>example:</strong>
             * <p>FCM,HUAWEI,LINK</p>
             */
            public Builder useChannels(String useChannels) {
                this.useChannels = useChannels;
                return this;
            }

            public Options build() {
                return new Options(this);
            } 

        } 

    }
    /**
     * 
     * {@link PushTask} extends {@link TeaModel}
     *
     * <p>PushTask</p>
     */
    public static class Target extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Platform")
        private String platform;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Target(Builder builder) {
            this.platform = builder.platform;
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Target create() {
            return builder().build();
        }

        /**
         * @return platform
         */
        public String getPlatform() {
            return this.platform;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String platform; 
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(Target model) {
                this.platform = model.platform;
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>目标设备的操作系统平台，支持 ANDROID、IOS、ALL。</p>
             * 
             * <strong>example:</strong>
             * <p>ALL</p>
             */
            public Builder platform(String platform) {
                this.platform = platform;
                return this;
            }

            /**
             * <p>目标维度类型，支持 DEVICE（按设备）、ACCOUNT（按账号）、TAG（按标签）、ALL（全量设备）、FILE（按上传文件，当前支持 DEVICE,<fileKey>）等。</p>
             * 
             * <strong>example:</strong>
             * <p>DEVICE</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>目标匹配值。DEVICE 或 ACCOUNT 时为英文逗号分隔标识列表；TAG 时为标签条件；FILE 时为 DEVICE,<fileKey>；ALL 时可留空。</p>
             * 
             * <strong>example:</strong>
             * <p>e2b19f0842094578a123456789abcdef</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Target build() {
                return new Target(this);
            } 

        } 

    }
}
