// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20180501.models;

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
 * {@link SendRcsMessageRequest} extends {@link RequestModel}
 *
 * <p>SendRcsMessageRequest</p>
 */
public class SendRcsMessageRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentId")
    private String agentId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Content")
    private Content content;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Extra")
    private String extra;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Recipient")
    private String recipient;

    private SendRcsMessageRequest(Builder builder) {
        super(builder);
        this.agentId = builder.agentId;
        this.content = builder.content;
        this.extra = builder.extra;
        this.recipient = builder.recipient;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendRcsMessageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentId
     */
    public String getAgentId() {
        return this.agentId;
    }

    /**
     * @return content
     */
    public Content getContent() {
        return this.content;
    }

    /**
     * @return extra
     */
    public String getExtra() {
        return this.extra;
    }

    /**
     * @return recipient
     */
    public String getRecipient() {
        return this.recipient;
    }

    public static final class Builder extends Request.Builder<SendRcsMessageRequest, Builder> {
        private String agentId; 
        private Content content; 
        private String extra; 
        private String recipient; 

        private Builder() {
            super();
        } 

        private Builder(SendRcsMessageRequest request) {
            super(request);
            this.agentId = request.agentId;
            this.content = request.content;
            this.extra = request.extra;
            this.recipient = request.recipient;
        } 

        /**
         * AgentId.
         */
        public Builder agentId(String agentId) {
            this.putQueryParameter("AgentId", agentId);
            this.agentId = agentId;
            return this;
        }

        /**
         * Content.
         */
        public Builder content(Content content) {
            String contentShrink = shrink(content, "Content", "json");
            this.putQueryParameter("Content", contentShrink);
            this.content = content;
            return this;
        }

        /**
         * Extra.
         */
        public Builder extra(String extra) {
            this.putQueryParameter("Extra", extra);
            this.extra = extra;
            return this;
        }

        /**
         * Recipient.
         */
        public Builder recipient(String recipient) {
            this.putQueryParameter("Recipient", recipient);
            this.recipient = recipient;
            return this;
        }

        @Override
        public SendRcsMessageRequest build() {
            return new SendRcsMessageRequest(this);
        } 

    } 

    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ContentInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileUrl")
        private String fileUrl;

        @com.aliyun.core.annotation.NameInMap("ThumbnailUrl")
        private String thumbnailUrl;

        private ContentInfo(Builder builder) {
            this.fileUrl = builder.fileUrl;
            this.thumbnailUrl = builder.thumbnailUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ContentInfo create() {
            return builder().build();
        }

        /**
         * @return fileUrl
         */
        public String getFileUrl() {
            return this.fileUrl;
        }

        /**
         * @return thumbnailUrl
         */
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public static final class Builder {
            private String fileUrl; 
            private String thumbnailUrl; 

            private Builder() {
            } 

            private Builder(ContentInfo model) {
                this.fileUrl = model.fileUrl;
                this.thumbnailUrl = model.thumbnailUrl;
            } 

            /**
             * FileUrl.
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * ThumbnailUrl.
             */
            public Builder thumbnailUrl(String thumbnailUrl) {
                this.thumbnailUrl = thumbnailUrl;
                return this;
            }

            public ContentInfo build() {
                return new ContentInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class Media extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ContentInfo")
        private ContentInfo contentInfo;

        @com.aliyun.core.annotation.NameInMap("Height")
        private String height;

        private Media(Builder builder) {
            this.contentInfo = builder.contentInfo;
            this.height = builder.height;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Media create() {
            return builder().build();
        }

        /**
         * @return contentInfo
         */
        public ContentInfo getContentInfo() {
            return this.contentInfo;
        }

        /**
         * @return height
         */
        public String getHeight() {
            return this.height;
        }

        public static final class Builder {
            private ContentInfo contentInfo; 
            private String height; 

            private Builder() {
            } 

            private Builder(Media model) {
                this.contentInfo = model.contentInfo;
                this.height = model.height;
            } 

            /**
             * ContentInfo.
             */
            public Builder contentInfo(ContentInfo contentInfo) {
                this.contentInfo = contentInfo;
                return this;
            }

            /**
             * Height.
             */
            public Builder height(String height) {
                this.height = height;
                return this;
            }

            public Media build() {
                return new Media(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class MediaContentInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileUrl")
        private String fileUrl;

        @com.aliyun.core.annotation.NameInMap("ThumbnailUrl")
        private String thumbnailUrl;

        private MediaContentInfo(Builder builder) {
            this.fileUrl = builder.fileUrl;
            this.thumbnailUrl = builder.thumbnailUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MediaContentInfo create() {
            return builder().build();
        }

        /**
         * @return fileUrl
         */
        public String getFileUrl() {
            return this.fileUrl;
        }

        /**
         * @return thumbnailUrl
         */
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public static final class Builder {
            private String fileUrl; 
            private String thumbnailUrl; 

            private Builder() {
            } 

            private Builder(MediaContentInfo model) {
                this.fileUrl = model.fileUrl;
                this.thumbnailUrl = model.thumbnailUrl;
            } 

            /**
             * FileUrl.
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * ThumbnailUrl.
             */
            public Builder thumbnailUrl(String thumbnailUrl) {
                this.thumbnailUrl = thumbnailUrl;
                return this;
            }

            public MediaContentInfo build() {
                return new MediaContentInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class CardContentsMedia extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ContentInfo")
        private MediaContentInfo contentInfo;

        @com.aliyun.core.annotation.NameInMap("Height")
        private String height;

        private CardContentsMedia(Builder builder) {
            this.contentInfo = builder.contentInfo;
            this.height = builder.height;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CardContentsMedia create() {
            return builder().build();
        }

        /**
         * @return contentInfo
         */
        public MediaContentInfo getContentInfo() {
            return this.contentInfo;
        }

        /**
         * @return height
         */
        public String getHeight() {
            return this.height;
        }

        public static final class Builder {
            private MediaContentInfo contentInfo; 
            private String height; 

            private Builder() {
            } 

            private Builder(CardContentsMedia model) {
                this.contentInfo = model.contentInfo;
                this.height = model.height;
            } 

            /**
             * ContentInfo.
             */
            public Builder contentInfo(MediaContentInfo contentInfo) {
                this.contentInfo = contentInfo;
                return this;
            }

            /**
             * Height.
             */
            public Builder height(String height) {
                this.height = height;
                return this;
            }

            public CardContentsMedia build() {
                return new CardContentsMedia(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class CreateCalendarEventAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private CreateCalendarEventAction(Builder builder) {
            this.description = builder.description;
            this.endTime = builder.endTime;
            this.startTime = builder.startTime;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateCalendarEventAction create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String description; 
            private Long endTime; 
            private Long startTime; 
            private String title; 

            private Builder() {
            } 

            private Builder(CreateCalendarEventAction model) {
                this.description = model.description;
                this.endTime = model.endTime;
                this.startTime = model.startTime;
                this.title = model.title;
            } 

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * EndTime.
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * StartTime.
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public CreateCalendarEventAction build() {
                return new CreateCalendarEventAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class DialAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PhoneNumber")
        private String phoneNumber;

        private DialAction(Builder builder) {
            this.phoneNumber = builder.phoneNumber;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DialAction create() {
            return builder().build();
        }

        /**
         * @return phoneNumber
         */
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public static final class Builder {
            private String phoneNumber; 

            private Builder() {
            } 

            private Builder(DialAction model) {
                this.phoneNumber = model.phoneNumber;
            } 

            /**
             * PhoneNumber.
             */
            public Builder phoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
                return this;
            }

            public DialAction build() {
                return new DialAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class OpenUrlAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Application")
        private String application;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        @com.aliyun.core.annotation.NameInMap("WebviewViewMode")
        private String webviewViewMode;

        private OpenUrlAction(Builder builder) {
            this.application = builder.application;
            this.description = builder.description;
            this.url = builder.url;
            this.webviewViewMode = builder.webviewViewMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OpenUrlAction create() {
            return builder().build();
        }

        /**
         * @return application
         */
        public String getApplication() {
            return this.application;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        /**
         * @return webviewViewMode
         */
        public String getWebviewViewMode() {
            return this.webviewViewMode;
        }

        public static final class Builder {
            private String application; 
            private String description; 
            private String url; 
            private String webviewViewMode; 

            private Builder() {
            } 

            private Builder(OpenUrlAction model) {
                this.application = model.application;
                this.description = model.description;
                this.url = model.url;
                this.webviewViewMode = model.webviewViewMode;
            } 

            /**
             * Application.
             */
            public Builder application(String application) {
                this.application = application;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Url.
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * WebviewViewMode.
             */
            public Builder webviewViewMode(String webviewViewMode) {
                this.webviewViewMode = webviewViewMode;
                return this;
            }

            public OpenUrlAction build() {
                return new OpenUrlAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class LatLong extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Latitude")
        private Double latitude;

        @com.aliyun.core.annotation.NameInMap("Longitude")
        private Double longitude;

        private LatLong(Builder builder) {
            this.latitude = builder.latitude;
            this.longitude = builder.longitude;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LatLong create() {
            return builder().build();
        }

        /**
         * @return latitude
         */
        public Double getLatitude() {
            return this.latitude;
        }

        /**
         * @return longitude
         */
        public Double getLongitude() {
            return this.longitude;
        }

        public static final class Builder {
            private Double latitude; 
            private Double longitude; 

            private Builder() {
            } 

            private Builder(LatLong model) {
                this.latitude = model.latitude;
                this.longitude = model.longitude;
            } 

            /**
             * Latitude.
             */
            public Builder latitude(Double latitude) {
                this.latitude = latitude;
                return this;
            }

            /**
             * Longitude.
             */
            public Builder longitude(Double longitude) {
                this.longitude = longitude;
                return this;
            }

            public LatLong build() {
                return new LatLong(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ViewLocationAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("LatLong")
        private LatLong latLong;

        @com.aliyun.core.annotation.NameInMap("Query")
        private String query;

        private ViewLocationAction(Builder builder) {
            this.label = builder.label;
            this.latLong = builder.latLong;
            this.query = builder.query;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ViewLocationAction create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return latLong
         */
        public LatLong getLatLong() {
            return this.latLong;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        public static final class Builder {
            private String label; 
            private LatLong latLong; 
            private String query; 

            private Builder() {
            } 

            private Builder(ViewLocationAction model) {
                this.label = model.label;
                this.latLong = model.latLong;
                this.query = model.query;
            } 

            /**
             * Label.
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * LatLong.
             */
            public Builder latLong(LatLong latLong) {
                this.latLong = latLong;
                return this;
            }

            /**
             * Query.
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            public ViewLocationAction build() {
                return new ViewLocationAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class Action extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateCalendarEventAction")
        private CreateCalendarEventAction createCalendarEventAction;

        @com.aliyun.core.annotation.NameInMap("DialAction")
        private DialAction dialAction;

        @com.aliyun.core.annotation.NameInMap("FallbackUrl")
        private String fallbackUrl;

        @com.aliyun.core.annotation.NameInMap("OpenUrlAction")
        private OpenUrlAction openUrlAction;

        @com.aliyun.core.annotation.NameInMap("PostbackData")
        private String postbackData;

        @com.aliyun.core.annotation.NameInMap("ShareLocationAction")
        private java.util.Map<String, ?> shareLocationAction;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        @com.aliyun.core.annotation.NameInMap("ViewLocationAction")
        private ViewLocationAction viewLocationAction;

        private Action(Builder builder) {
            this.createCalendarEventAction = builder.createCalendarEventAction;
            this.dialAction = builder.dialAction;
            this.fallbackUrl = builder.fallbackUrl;
            this.openUrlAction = builder.openUrlAction;
            this.postbackData = builder.postbackData;
            this.shareLocationAction = builder.shareLocationAction;
            this.text = builder.text;
            this.viewLocationAction = builder.viewLocationAction;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Action create() {
            return builder().build();
        }

        /**
         * @return createCalendarEventAction
         */
        public CreateCalendarEventAction getCreateCalendarEventAction() {
            return this.createCalendarEventAction;
        }

        /**
         * @return dialAction
         */
        public DialAction getDialAction() {
            return this.dialAction;
        }

        /**
         * @return fallbackUrl
         */
        public String getFallbackUrl() {
            return this.fallbackUrl;
        }

        /**
         * @return openUrlAction
         */
        public OpenUrlAction getOpenUrlAction() {
            return this.openUrlAction;
        }

        /**
         * @return postbackData
         */
        public String getPostbackData() {
            return this.postbackData;
        }

        /**
         * @return shareLocationAction
         */
        public java.util.Map<String, ?> getShareLocationAction() {
            return this.shareLocationAction;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        /**
         * @return viewLocationAction
         */
        public ViewLocationAction getViewLocationAction() {
            return this.viewLocationAction;
        }

        public static final class Builder {
            private CreateCalendarEventAction createCalendarEventAction; 
            private DialAction dialAction; 
            private String fallbackUrl; 
            private OpenUrlAction openUrlAction; 
            private String postbackData; 
            private java.util.Map<String, ?> shareLocationAction; 
            private String text; 
            private ViewLocationAction viewLocationAction; 

            private Builder() {
            } 

            private Builder(Action model) {
                this.createCalendarEventAction = model.createCalendarEventAction;
                this.dialAction = model.dialAction;
                this.fallbackUrl = model.fallbackUrl;
                this.openUrlAction = model.openUrlAction;
                this.postbackData = model.postbackData;
                this.shareLocationAction = model.shareLocationAction;
                this.text = model.text;
                this.viewLocationAction = model.viewLocationAction;
            } 

            /**
             * CreateCalendarEventAction.
             */
            public Builder createCalendarEventAction(CreateCalendarEventAction createCalendarEventAction) {
                this.createCalendarEventAction = createCalendarEventAction;
                return this;
            }

            /**
             * DialAction.
             */
            public Builder dialAction(DialAction dialAction) {
                this.dialAction = dialAction;
                return this;
            }

            /**
             * FallbackUrl.
             */
            public Builder fallbackUrl(String fallbackUrl) {
                this.fallbackUrl = fallbackUrl;
                return this;
            }

            /**
             * OpenUrlAction.
             */
            public Builder openUrlAction(OpenUrlAction openUrlAction) {
                this.openUrlAction = openUrlAction;
                return this;
            }

            /**
             * PostbackData.
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * ShareLocationAction.
             */
            public Builder shareLocationAction(java.util.Map<String, ?> shareLocationAction) {
                this.shareLocationAction = shareLocationAction;
                return this;
            }

            /**
             * Text.
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * ViewLocationAction.
             */
            public Builder viewLocationAction(ViewLocationAction viewLocationAction) {
                this.viewLocationAction = viewLocationAction;
                return this;
            }

            public Action build() {
                return new Action(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class Reply extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PostbackData")
        private String postbackData;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        private Reply(Builder builder) {
            this.postbackData = builder.postbackData;
            this.text = builder.text;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Reply create() {
            return builder().build();
        }

        /**
         * @return postbackData
         */
        public String getPostbackData() {
            return this.postbackData;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        public static final class Builder {
            private String postbackData; 
            private String text; 

            private Builder() {
            } 

            private Builder(Reply model) {
                this.postbackData = model.postbackData;
                this.text = model.text;
            } 

            /**
             * PostbackData.
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * Text.
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            public Reply build() {
                return new Reply(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class Suggestions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private Action action;

        @com.aliyun.core.annotation.NameInMap("Reply")
        private Reply reply;

        @com.aliyun.core.annotation.NameInMap("SuggestionDisplay")
        private String suggestionDisplay;

        private Suggestions(Builder builder) {
            this.action = builder.action;
            this.reply = builder.reply;
            this.suggestionDisplay = builder.suggestionDisplay;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Suggestions create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public Action getAction() {
            return this.action;
        }

        /**
         * @return reply
         */
        public Reply getReply() {
            return this.reply;
        }

        /**
         * @return suggestionDisplay
         */
        public String getSuggestionDisplay() {
            return this.suggestionDisplay;
        }

        public static final class Builder {
            private Action action; 
            private Reply reply; 
            private String suggestionDisplay; 

            private Builder() {
            } 

            private Builder(Suggestions model) {
                this.action = model.action;
                this.reply = model.reply;
                this.suggestionDisplay = model.suggestionDisplay;
            } 

            /**
             * Action.
             */
            public Builder action(Action action) {
                this.action = action;
                return this;
            }

            /**
             * Reply.
             */
            public Builder reply(Reply reply) {
                this.reply = reply;
                return this;
            }

            /**
             * SuggestionDisplay.
             */
            public Builder suggestionDisplay(String suggestionDisplay) {
                this.suggestionDisplay = suggestionDisplay;
                return this;
            }

            public Suggestions build() {
                return new Suggestions(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class CardContents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Media")
        private CardContentsMedia media;

        @com.aliyun.core.annotation.NameInMap("Suggestions")
        private java.util.List<Suggestions> suggestions;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private CardContents(Builder builder) {
            this.description = builder.description;
            this.media = builder.media;
            this.suggestions = builder.suggestions;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CardContents create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return media
         */
        public CardContentsMedia getMedia() {
            return this.media;
        }

        /**
         * @return suggestions
         */
        public java.util.List<Suggestions> getSuggestions() {
            return this.suggestions;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String description; 
            private CardContentsMedia media; 
            private java.util.List<Suggestions> suggestions; 
            private String title; 

            private Builder() {
            } 

            private Builder(CardContents model) {
                this.description = model.description;
                this.media = model.media;
                this.suggestions = model.suggestions;
                this.title = model.title;
            } 

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Media.
             */
            public Builder media(CardContentsMedia media) {
                this.media = media;
                return this;
            }

            /**
             * Suggestions.
             */
            public Builder suggestions(java.util.List<Suggestions> suggestions) {
                this.suggestions = suggestions;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public CardContents build() {
                return new CardContents(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class CarouselCard extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CardContents")
        private java.util.List<CardContents> cardContents;

        @com.aliyun.core.annotation.NameInMap("CardWidth")
        private String cardWidth;

        private CarouselCard(Builder builder) {
            this.cardContents = builder.cardContents;
            this.cardWidth = builder.cardWidth;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CarouselCard create() {
            return builder().build();
        }

        /**
         * @return cardContents
         */
        public java.util.List<CardContents> getCardContents() {
            return this.cardContents;
        }

        /**
         * @return cardWidth
         */
        public String getCardWidth() {
            return this.cardWidth;
        }

        public static final class Builder {
            private java.util.List<CardContents> cardContents; 
            private String cardWidth; 

            private Builder() {
            } 

            private Builder(CarouselCard model) {
                this.cardContents = model.cardContents;
                this.cardWidth = model.cardWidth;
            } 

            /**
             * CardContents.
             */
            public Builder cardContents(java.util.List<CardContents> cardContents) {
                this.cardContents = cardContents;
                return this;
            }

            /**
             * CardWidth.
             */
            public Builder cardWidth(String cardWidth) {
                this.cardWidth = cardWidth;
                return this;
            }

            public CarouselCard build() {
                return new CarouselCard(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class CardContentMediaContentInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileUrl")
        private String fileUrl;

        @com.aliyun.core.annotation.NameInMap("ThumbnailUrl")
        private String thumbnailUrl;

        private CardContentMediaContentInfo(Builder builder) {
            this.fileUrl = builder.fileUrl;
            this.thumbnailUrl = builder.thumbnailUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CardContentMediaContentInfo create() {
            return builder().build();
        }

        /**
         * @return fileUrl
         */
        public String getFileUrl() {
            return this.fileUrl;
        }

        /**
         * @return thumbnailUrl
         */
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public static final class Builder {
            private String fileUrl; 
            private String thumbnailUrl; 

            private Builder() {
            } 

            private Builder(CardContentMediaContentInfo model) {
                this.fileUrl = model.fileUrl;
                this.thumbnailUrl = model.thumbnailUrl;
            } 

            /**
             * FileUrl.
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * ThumbnailUrl.
             */
            public Builder thumbnailUrl(String thumbnailUrl) {
                this.thumbnailUrl = thumbnailUrl;
                return this;
            }

            public CardContentMediaContentInfo build() {
                return new CardContentMediaContentInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class CardContentMedia extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ContentInfo")
        private CardContentMediaContentInfo contentInfo;

        @com.aliyun.core.annotation.NameInMap("Height")
        private String height;

        private CardContentMedia(Builder builder) {
            this.contentInfo = builder.contentInfo;
            this.height = builder.height;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CardContentMedia create() {
            return builder().build();
        }

        /**
         * @return contentInfo
         */
        public CardContentMediaContentInfo getContentInfo() {
            return this.contentInfo;
        }

        /**
         * @return height
         */
        public String getHeight() {
            return this.height;
        }

        public static final class Builder {
            private CardContentMediaContentInfo contentInfo; 
            private String height; 

            private Builder() {
            } 

            private Builder(CardContentMedia model) {
                this.contentInfo = model.contentInfo;
                this.height = model.height;
            } 

            /**
             * ContentInfo.
             */
            public Builder contentInfo(CardContentMediaContentInfo contentInfo) {
                this.contentInfo = contentInfo;
                return this;
            }

            /**
             * Height.
             */
            public Builder height(String height) {
                this.height = height;
                return this;
            }

            public CardContentMedia build() {
                return new CardContentMedia(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ActionCreateCalendarEventAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private ActionCreateCalendarEventAction(Builder builder) {
            this.description = builder.description;
            this.endTime = builder.endTime;
            this.startTime = builder.startTime;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ActionCreateCalendarEventAction create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String description; 
            private Long endTime; 
            private Long startTime; 
            private String title; 

            private Builder() {
            } 

            private Builder(ActionCreateCalendarEventAction model) {
                this.description = model.description;
                this.endTime = model.endTime;
                this.startTime = model.startTime;
                this.title = model.title;
            } 

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * EndTime.
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * StartTime.
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public ActionCreateCalendarEventAction build() {
                return new ActionCreateCalendarEventAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ActionDialAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PhoneNumber")
        private String phoneNumber;

        private ActionDialAction(Builder builder) {
            this.phoneNumber = builder.phoneNumber;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ActionDialAction create() {
            return builder().build();
        }

        /**
         * @return phoneNumber
         */
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public static final class Builder {
            private String phoneNumber; 

            private Builder() {
            } 

            private Builder(ActionDialAction model) {
                this.phoneNumber = model.phoneNumber;
            } 

            /**
             * PhoneNumber.
             */
            public Builder phoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
                return this;
            }

            public ActionDialAction build() {
                return new ActionDialAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ActionOpenUrlAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Application")
        private String application;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        @com.aliyun.core.annotation.NameInMap("WebviewViewMode")
        private String webviewViewMode;

        private ActionOpenUrlAction(Builder builder) {
            this.application = builder.application;
            this.description = builder.description;
            this.url = builder.url;
            this.webviewViewMode = builder.webviewViewMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ActionOpenUrlAction create() {
            return builder().build();
        }

        /**
         * @return application
         */
        public String getApplication() {
            return this.application;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        /**
         * @return webviewViewMode
         */
        public String getWebviewViewMode() {
            return this.webviewViewMode;
        }

        public static final class Builder {
            private String application; 
            private String description; 
            private String url; 
            private String webviewViewMode; 

            private Builder() {
            } 

            private Builder(ActionOpenUrlAction model) {
                this.application = model.application;
                this.description = model.description;
                this.url = model.url;
                this.webviewViewMode = model.webviewViewMode;
            } 

            /**
             * Application.
             */
            public Builder application(String application) {
                this.application = application;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Url.
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * WebviewViewMode.
             */
            public Builder webviewViewMode(String webviewViewMode) {
                this.webviewViewMode = webviewViewMode;
                return this;
            }

            public ActionOpenUrlAction build() {
                return new ActionOpenUrlAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ViewLocationActionLatLong extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Latitude")
        private Double latitude;

        @com.aliyun.core.annotation.NameInMap("Longitude")
        private Double longitude;

        private ViewLocationActionLatLong(Builder builder) {
            this.latitude = builder.latitude;
            this.longitude = builder.longitude;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ViewLocationActionLatLong create() {
            return builder().build();
        }

        /**
         * @return latitude
         */
        public Double getLatitude() {
            return this.latitude;
        }

        /**
         * @return longitude
         */
        public Double getLongitude() {
            return this.longitude;
        }

        public static final class Builder {
            private Double latitude; 
            private Double longitude; 

            private Builder() {
            } 

            private Builder(ViewLocationActionLatLong model) {
                this.latitude = model.latitude;
                this.longitude = model.longitude;
            } 

            /**
             * Latitude.
             */
            public Builder latitude(Double latitude) {
                this.latitude = latitude;
                return this;
            }

            /**
             * Longitude.
             */
            public Builder longitude(Double longitude) {
                this.longitude = longitude;
                return this;
            }

            public ViewLocationActionLatLong build() {
                return new ViewLocationActionLatLong(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ActionViewLocationAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("LatLong")
        private ViewLocationActionLatLong latLong;

        @com.aliyun.core.annotation.NameInMap("Query")
        private String query;

        private ActionViewLocationAction(Builder builder) {
            this.label = builder.label;
            this.latLong = builder.latLong;
            this.query = builder.query;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ActionViewLocationAction create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return latLong
         */
        public ViewLocationActionLatLong getLatLong() {
            return this.latLong;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        public static final class Builder {
            private String label; 
            private ViewLocationActionLatLong latLong; 
            private String query; 

            private Builder() {
            } 

            private Builder(ActionViewLocationAction model) {
                this.label = model.label;
                this.latLong = model.latLong;
                this.query = model.query;
            } 

            /**
             * Label.
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * LatLong.
             */
            public Builder latLong(ViewLocationActionLatLong latLong) {
                this.latLong = latLong;
                return this;
            }

            /**
             * Query.
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            public ActionViewLocationAction build() {
                return new ActionViewLocationAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class SuggestionsAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateCalendarEventAction")
        private ActionCreateCalendarEventAction createCalendarEventAction;

        @com.aliyun.core.annotation.NameInMap("DialAction")
        private ActionDialAction dialAction;

        @com.aliyun.core.annotation.NameInMap("FallbackUrl")
        private String fallbackUrl;

        @com.aliyun.core.annotation.NameInMap("OpenUrlAction")
        private ActionOpenUrlAction openUrlAction;

        @com.aliyun.core.annotation.NameInMap("PostbackData")
        private String postbackData;

        @com.aliyun.core.annotation.NameInMap("ShareLocationAction")
        private java.util.Map<String, ?> shareLocationAction;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        @com.aliyun.core.annotation.NameInMap("ViewLocationAction")
        private ActionViewLocationAction viewLocationAction;

        private SuggestionsAction(Builder builder) {
            this.createCalendarEventAction = builder.createCalendarEventAction;
            this.dialAction = builder.dialAction;
            this.fallbackUrl = builder.fallbackUrl;
            this.openUrlAction = builder.openUrlAction;
            this.postbackData = builder.postbackData;
            this.shareLocationAction = builder.shareLocationAction;
            this.text = builder.text;
            this.viewLocationAction = builder.viewLocationAction;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuggestionsAction create() {
            return builder().build();
        }

        /**
         * @return createCalendarEventAction
         */
        public ActionCreateCalendarEventAction getCreateCalendarEventAction() {
            return this.createCalendarEventAction;
        }

        /**
         * @return dialAction
         */
        public ActionDialAction getDialAction() {
            return this.dialAction;
        }

        /**
         * @return fallbackUrl
         */
        public String getFallbackUrl() {
            return this.fallbackUrl;
        }

        /**
         * @return openUrlAction
         */
        public ActionOpenUrlAction getOpenUrlAction() {
            return this.openUrlAction;
        }

        /**
         * @return postbackData
         */
        public String getPostbackData() {
            return this.postbackData;
        }

        /**
         * @return shareLocationAction
         */
        public java.util.Map<String, ?> getShareLocationAction() {
            return this.shareLocationAction;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        /**
         * @return viewLocationAction
         */
        public ActionViewLocationAction getViewLocationAction() {
            return this.viewLocationAction;
        }

        public static final class Builder {
            private ActionCreateCalendarEventAction createCalendarEventAction; 
            private ActionDialAction dialAction; 
            private String fallbackUrl; 
            private ActionOpenUrlAction openUrlAction; 
            private String postbackData; 
            private java.util.Map<String, ?> shareLocationAction; 
            private String text; 
            private ActionViewLocationAction viewLocationAction; 

            private Builder() {
            } 

            private Builder(SuggestionsAction model) {
                this.createCalendarEventAction = model.createCalendarEventAction;
                this.dialAction = model.dialAction;
                this.fallbackUrl = model.fallbackUrl;
                this.openUrlAction = model.openUrlAction;
                this.postbackData = model.postbackData;
                this.shareLocationAction = model.shareLocationAction;
                this.text = model.text;
                this.viewLocationAction = model.viewLocationAction;
            } 

            /**
             * CreateCalendarEventAction.
             */
            public Builder createCalendarEventAction(ActionCreateCalendarEventAction createCalendarEventAction) {
                this.createCalendarEventAction = createCalendarEventAction;
                return this;
            }

            /**
             * DialAction.
             */
            public Builder dialAction(ActionDialAction dialAction) {
                this.dialAction = dialAction;
                return this;
            }

            /**
             * FallbackUrl.
             */
            public Builder fallbackUrl(String fallbackUrl) {
                this.fallbackUrl = fallbackUrl;
                return this;
            }

            /**
             * OpenUrlAction.
             */
            public Builder openUrlAction(ActionOpenUrlAction openUrlAction) {
                this.openUrlAction = openUrlAction;
                return this;
            }

            /**
             * PostbackData.
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * ShareLocationAction.
             */
            public Builder shareLocationAction(java.util.Map<String, ?> shareLocationAction) {
                this.shareLocationAction = shareLocationAction;
                return this;
            }

            /**
             * Text.
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * ViewLocationAction.
             */
            public Builder viewLocationAction(ActionViewLocationAction viewLocationAction) {
                this.viewLocationAction = viewLocationAction;
                return this;
            }

            public SuggestionsAction build() {
                return new SuggestionsAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class SuggestionsReply extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PostbackData")
        private String postbackData;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        private SuggestionsReply(Builder builder) {
            this.postbackData = builder.postbackData;
            this.text = builder.text;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuggestionsReply create() {
            return builder().build();
        }

        /**
         * @return postbackData
         */
        public String getPostbackData() {
            return this.postbackData;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        public static final class Builder {
            private String postbackData; 
            private String text; 

            private Builder() {
            } 

            private Builder(SuggestionsReply model) {
                this.postbackData = model.postbackData;
                this.text = model.text;
            } 

            /**
             * PostbackData.
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * Text.
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            public SuggestionsReply build() {
                return new SuggestionsReply(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class CardContentSuggestions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private SuggestionsAction action;

        @com.aliyun.core.annotation.NameInMap("Reply")
        private SuggestionsReply reply;

        @com.aliyun.core.annotation.NameInMap("SuggestionDisplay")
        private String suggestionDisplay;

        private CardContentSuggestions(Builder builder) {
            this.action = builder.action;
            this.reply = builder.reply;
            this.suggestionDisplay = builder.suggestionDisplay;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CardContentSuggestions create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public SuggestionsAction getAction() {
            return this.action;
        }

        /**
         * @return reply
         */
        public SuggestionsReply getReply() {
            return this.reply;
        }

        /**
         * @return suggestionDisplay
         */
        public String getSuggestionDisplay() {
            return this.suggestionDisplay;
        }

        public static final class Builder {
            private SuggestionsAction action; 
            private SuggestionsReply reply; 
            private String suggestionDisplay; 

            private Builder() {
            } 

            private Builder(CardContentSuggestions model) {
                this.action = model.action;
                this.reply = model.reply;
                this.suggestionDisplay = model.suggestionDisplay;
            } 

            /**
             * Action.
             */
            public Builder action(SuggestionsAction action) {
                this.action = action;
                return this;
            }

            /**
             * Reply.
             */
            public Builder reply(SuggestionsReply reply) {
                this.reply = reply;
                return this;
            }

            /**
             * SuggestionDisplay.
             */
            public Builder suggestionDisplay(String suggestionDisplay) {
                this.suggestionDisplay = suggestionDisplay;
                return this;
            }

            public CardContentSuggestions build() {
                return new CardContentSuggestions(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class CardContent extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Media")
        private CardContentMedia media;

        @com.aliyun.core.annotation.NameInMap("Suggestions")
        private java.util.List<CardContentSuggestions> suggestions;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private CardContent(Builder builder) {
            this.description = builder.description;
            this.media = builder.media;
            this.suggestions = builder.suggestions;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CardContent create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return media
         */
        public CardContentMedia getMedia() {
            return this.media;
        }

        /**
         * @return suggestions
         */
        public java.util.List<CardContentSuggestions> getSuggestions() {
            return this.suggestions;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String description; 
            private CardContentMedia media; 
            private java.util.List<CardContentSuggestions> suggestions; 
            private String title; 

            private Builder() {
            } 

            private Builder(CardContent model) {
                this.description = model.description;
                this.media = model.media;
                this.suggestions = model.suggestions;
                this.title = model.title;
            } 

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Media.
             */
            public Builder media(CardContentMedia media) {
                this.media = media;
                return this;
            }

            /**
             * Suggestions.
             */
            public Builder suggestions(java.util.List<CardContentSuggestions> suggestions) {
                this.suggestions = suggestions;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public CardContent build() {
                return new CardContent(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class StandaloneCard extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CardContent")
        private CardContent cardContent;

        @com.aliyun.core.annotation.NameInMap("CardOrientation")
        private String cardOrientation;

        @com.aliyun.core.annotation.NameInMap("ThumbnailImageAlignment")
        private String thumbnailImageAlignment;

        private StandaloneCard(Builder builder) {
            this.cardContent = builder.cardContent;
            this.cardOrientation = builder.cardOrientation;
            this.thumbnailImageAlignment = builder.thumbnailImageAlignment;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StandaloneCard create() {
            return builder().build();
        }

        /**
         * @return cardContent
         */
        public CardContent getCardContent() {
            return this.cardContent;
        }

        /**
         * @return cardOrientation
         */
        public String getCardOrientation() {
            return this.cardOrientation;
        }

        /**
         * @return thumbnailImageAlignment
         */
        public String getThumbnailImageAlignment() {
            return this.thumbnailImageAlignment;
        }

        public static final class Builder {
            private CardContent cardContent; 
            private String cardOrientation; 
            private String thumbnailImageAlignment; 

            private Builder() {
            } 

            private Builder(StandaloneCard model) {
                this.cardContent = model.cardContent;
                this.cardOrientation = model.cardOrientation;
                this.thumbnailImageAlignment = model.thumbnailImageAlignment;
            } 

            /**
             * CardContent.
             */
            public Builder cardContent(CardContent cardContent) {
                this.cardContent = cardContent;
                return this;
            }

            /**
             * CardOrientation.
             */
            public Builder cardOrientation(String cardOrientation) {
                this.cardOrientation = cardOrientation;
                return this;
            }

            /**
             * ThumbnailImageAlignment.
             */
            public Builder thumbnailImageAlignment(String thumbnailImageAlignment) {
                this.thumbnailImageAlignment = thumbnailImageAlignment;
                return this;
            }

            public StandaloneCard build() {
                return new StandaloneCard(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class RichCard extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CarouselCard")
        private CarouselCard carouselCard;

        @com.aliyun.core.annotation.NameInMap("StandaloneCard")
        private StandaloneCard standaloneCard;

        private RichCard(Builder builder) {
            this.carouselCard = builder.carouselCard;
            this.standaloneCard = builder.standaloneCard;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RichCard create() {
            return builder().build();
        }

        /**
         * @return carouselCard
         */
        public CarouselCard getCarouselCard() {
            return this.carouselCard;
        }

        /**
         * @return standaloneCard
         */
        public StandaloneCard getStandaloneCard() {
            return this.standaloneCard;
        }

        public static final class Builder {
            private CarouselCard carouselCard; 
            private StandaloneCard standaloneCard; 

            private Builder() {
            } 

            private Builder(RichCard model) {
                this.carouselCard = model.carouselCard;
                this.standaloneCard = model.standaloneCard;
            } 

            /**
             * CarouselCard.
             */
            public Builder carouselCard(CarouselCard carouselCard) {
                this.carouselCard = carouselCard;
                return this;
            }

            /**
             * StandaloneCard.
             */
            public Builder standaloneCard(StandaloneCard standaloneCard) {
                this.standaloneCard = standaloneCard;
                return this;
            }

            public RichCard build() {
                return new RichCard(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class SuggestionsActionCreateCalendarEventAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private SuggestionsActionCreateCalendarEventAction(Builder builder) {
            this.description = builder.description;
            this.endTime = builder.endTime;
            this.startTime = builder.startTime;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuggestionsActionCreateCalendarEventAction create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String description; 
            private Long endTime; 
            private Long startTime; 
            private String title; 

            private Builder() {
            } 

            private Builder(SuggestionsActionCreateCalendarEventAction model) {
                this.description = model.description;
                this.endTime = model.endTime;
                this.startTime = model.startTime;
                this.title = model.title;
            } 

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * EndTime.
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * StartTime.
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public SuggestionsActionCreateCalendarEventAction build() {
                return new SuggestionsActionCreateCalendarEventAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class SuggestionsActionDialAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PhoneNumber")
        private String phoneNumber;

        private SuggestionsActionDialAction(Builder builder) {
            this.phoneNumber = builder.phoneNumber;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuggestionsActionDialAction create() {
            return builder().build();
        }

        /**
         * @return phoneNumber
         */
        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public static final class Builder {
            private String phoneNumber; 

            private Builder() {
            } 

            private Builder(SuggestionsActionDialAction model) {
                this.phoneNumber = model.phoneNumber;
            } 

            /**
             * PhoneNumber.
             */
            public Builder phoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
                return this;
            }

            public SuggestionsActionDialAction build() {
                return new SuggestionsActionDialAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class SuggestionsActionOpenUrlAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Application")
        private String application;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        @com.aliyun.core.annotation.NameInMap("WebviewViewMode")
        private String webviewViewMode;

        private SuggestionsActionOpenUrlAction(Builder builder) {
            this.application = builder.application;
            this.description = builder.description;
            this.url = builder.url;
            this.webviewViewMode = builder.webviewViewMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuggestionsActionOpenUrlAction create() {
            return builder().build();
        }

        /**
         * @return application
         */
        public String getApplication() {
            return this.application;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        /**
         * @return webviewViewMode
         */
        public String getWebviewViewMode() {
            return this.webviewViewMode;
        }

        public static final class Builder {
            private String application; 
            private String description; 
            private String url; 
            private String webviewViewMode; 

            private Builder() {
            } 

            private Builder(SuggestionsActionOpenUrlAction model) {
                this.application = model.application;
                this.description = model.description;
                this.url = model.url;
                this.webviewViewMode = model.webviewViewMode;
            } 

            /**
             * Application.
             */
            public Builder application(String application) {
                this.application = application;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Url.
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * WebviewViewMode.
             */
            public Builder webviewViewMode(String webviewViewMode) {
                this.webviewViewMode = webviewViewMode;
                return this;
            }

            public SuggestionsActionOpenUrlAction build() {
                return new SuggestionsActionOpenUrlAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ActionViewLocationActionLatLong extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Latitude")
        private Double latitude;

        @com.aliyun.core.annotation.NameInMap("Longitude")
        private Double longitude;

        private ActionViewLocationActionLatLong(Builder builder) {
            this.latitude = builder.latitude;
            this.longitude = builder.longitude;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ActionViewLocationActionLatLong create() {
            return builder().build();
        }

        /**
         * @return latitude
         */
        public Double getLatitude() {
            return this.latitude;
        }

        /**
         * @return longitude
         */
        public Double getLongitude() {
            return this.longitude;
        }

        public static final class Builder {
            private Double latitude; 
            private Double longitude; 

            private Builder() {
            } 

            private Builder(ActionViewLocationActionLatLong model) {
                this.latitude = model.latitude;
                this.longitude = model.longitude;
            } 

            /**
             * Latitude.
             */
            public Builder latitude(Double latitude) {
                this.latitude = latitude;
                return this;
            }

            /**
             * Longitude.
             */
            public Builder longitude(Double longitude) {
                this.longitude = longitude;
                return this;
            }

            public ActionViewLocationActionLatLong build() {
                return new ActionViewLocationActionLatLong(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class SuggestionsActionViewLocationAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("LatLong")
        private ActionViewLocationActionLatLong latLong;

        @com.aliyun.core.annotation.NameInMap("Query")
        private String query;

        private SuggestionsActionViewLocationAction(Builder builder) {
            this.label = builder.label;
            this.latLong = builder.latLong;
            this.query = builder.query;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuggestionsActionViewLocationAction create() {
            return builder().build();
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return latLong
         */
        public ActionViewLocationActionLatLong getLatLong() {
            return this.latLong;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        public static final class Builder {
            private String label; 
            private ActionViewLocationActionLatLong latLong; 
            private String query; 

            private Builder() {
            } 

            private Builder(SuggestionsActionViewLocationAction model) {
                this.label = model.label;
                this.latLong = model.latLong;
                this.query = model.query;
            } 

            /**
             * Label.
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * LatLong.
             */
            public Builder latLong(ActionViewLocationActionLatLong latLong) {
                this.latLong = latLong;
                return this;
            }

            /**
             * Query.
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            public SuggestionsActionViewLocationAction build() {
                return new SuggestionsActionViewLocationAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ContentSuggestionsAction extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateCalendarEventAction")
        private SuggestionsActionCreateCalendarEventAction createCalendarEventAction;

        @com.aliyun.core.annotation.NameInMap("DialAction")
        private SuggestionsActionDialAction dialAction;

        @com.aliyun.core.annotation.NameInMap("FallbackUrl")
        private String fallbackUrl;

        @com.aliyun.core.annotation.NameInMap("OpenUrlAction")
        private SuggestionsActionOpenUrlAction openUrlAction;

        @com.aliyun.core.annotation.NameInMap("PostbackData")
        private String postbackData;

        @com.aliyun.core.annotation.NameInMap("ShareLocationAction")
        private java.util.Map<String, ?> shareLocationAction;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        @com.aliyun.core.annotation.NameInMap("ViewLocationAction")
        private SuggestionsActionViewLocationAction viewLocationAction;

        private ContentSuggestionsAction(Builder builder) {
            this.createCalendarEventAction = builder.createCalendarEventAction;
            this.dialAction = builder.dialAction;
            this.fallbackUrl = builder.fallbackUrl;
            this.openUrlAction = builder.openUrlAction;
            this.postbackData = builder.postbackData;
            this.shareLocationAction = builder.shareLocationAction;
            this.text = builder.text;
            this.viewLocationAction = builder.viewLocationAction;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ContentSuggestionsAction create() {
            return builder().build();
        }

        /**
         * @return createCalendarEventAction
         */
        public SuggestionsActionCreateCalendarEventAction getCreateCalendarEventAction() {
            return this.createCalendarEventAction;
        }

        /**
         * @return dialAction
         */
        public SuggestionsActionDialAction getDialAction() {
            return this.dialAction;
        }

        /**
         * @return fallbackUrl
         */
        public String getFallbackUrl() {
            return this.fallbackUrl;
        }

        /**
         * @return openUrlAction
         */
        public SuggestionsActionOpenUrlAction getOpenUrlAction() {
            return this.openUrlAction;
        }

        /**
         * @return postbackData
         */
        public String getPostbackData() {
            return this.postbackData;
        }

        /**
         * @return shareLocationAction
         */
        public java.util.Map<String, ?> getShareLocationAction() {
            return this.shareLocationAction;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        /**
         * @return viewLocationAction
         */
        public SuggestionsActionViewLocationAction getViewLocationAction() {
            return this.viewLocationAction;
        }

        public static final class Builder {
            private SuggestionsActionCreateCalendarEventAction createCalendarEventAction; 
            private SuggestionsActionDialAction dialAction; 
            private String fallbackUrl; 
            private SuggestionsActionOpenUrlAction openUrlAction; 
            private String postbackData; 
            private java.util.Map<String, ?> shareLocationAction; 
            private String text; 
            private SuggestionsActionViewLocationAction viewLocationAction; 

            private Builder() {
            } 

            private Builder(ContentSuggestionsAction model) {
                this.createCalendarEventAction = model.createCalendarEventAction;
                this.dialAction = model.dialAction;
                this.fallbackUrl = model.fallbackUrl;
                this.openUrlAction = model.openUrlAction;
                this.postbackData = model.postbackData;
                this.shareLocationAction = model.shareLocationAction;
                this.text = model.text;
                this.viewLocationAction = model.viewLocationAction;
            } 

            /**
             * CreateCalendarEventAction.
             */
            public Builder createCalendarEventAction(SuggestionsActionCreateCalendarEventAction createCalendarEventAction) {
                this.createCalendarEventAction = createCalendarEventAction;
                return this;
            }

            /**
             * DialAction.
             */
            public Builder dialAction(SuggestionsActionDialAction dialAction) {
                this.dialAction = dialAction;
                return this;
            }

            /**
             * FallbackUrl.
             */
            public Builder fallbackUrl(String fallbackUrl) {
                this.fallbackUrl = fallbackUrl;
                return this;
            }

            /**
             * OpenUrlAction.
             */
            public Builder openUrlAction(SuggestionsActionOpenUrlAction openUrlAction) {
                this.openUrlAction = openUrlAction;
                return this;
            }

            /**
             * PostbackData.
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * ShareLocationAction.
             */
            public Builder shareLocationAction(java.util.Map<String, ?> shareLocationAction) {
                this.shareLocationAction = shareLocationAction;
                return this;
            }

            /**
             * Text.
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * ViewLocationAction.
             */
            public Builder viewLocationAction(SuggestionsActionViewLocationAction viewLocationAction) {
                this.viewLocationAction = viewLocationAction;
                return this;
            }

            public ContentSuggestionsAction build() {
                return new ContentSuggestionsAction(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ContentSuggestionsReply extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PostbackData")
        private String postbackData;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        private ContentSuggestionsReply(Builder builder) {
            this.postbackData = builder.postbackData;
            this.text = builder.text;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ContentSuggestionsReply create() {
            return builder().build();
        }

        /**
         * @return postbackData
         */
        public String getPostbackData() {
            return this.postbackData;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        public static final class Builder {
            private String postbackData; 
            private String text; 

            private Builder() {
            } 

            private Builder(ContentSuggestionsReply model) {
                this.postbackData = model.postbackData;
                this.text = model.text;
            } 

            /**
             * PostbackData.
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * Text.
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            public ContentSuggestionsReply build() {
                return new ContentSuggestionsReply(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class ContentSuggestions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private ContentSuggestionsAction action;

        @com.aliyun.core.annotation.NameInMap("Reply")
        private ContentSuggestionsReply reply;

        @com.aliyun.core.annotation.NameInMap("SuggestionDisplay")
        private String suggestionDisplay;

        private ContentSuggestions(Builder builder) {
            this.action = builder.action;
            this.reply = builder.reply;
            this.suggestionDisplay = builder.suggestionDisplay;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ContentSuggestions create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public ContentSuggestionsAction getAction() {
            return this.action;
        }

        /**
         * @return reply
         */
        public ContentSuggestionsReply getReply() {
            return this.reply;
        }

        /**
         * @return suggestionDisplay
         */
        public String getSuggestionDisplay() {
            return this.suggestionDisplay;
        }

        public static final class Builder {
            private ContentSuggestionsAction action; 
            private ContentSuggestionsReply reply; 
            private String suggestionDisplay; 

            private Builder() {
            } 

            private Builder(ContentSuggestions model) {
                this.action = model.action;
                this.reply = model.reply;
                this.suggestionDisplay = model.suggestionDisplay;
            } 

            /**
             * Action.
             */
            public Builder action(ContentSuggestionsAction action) {
                this.action = action;
                return this;
            }

            /**
             * Reply.
             */
            public Builder reply(ContentSuggestionsReply reply) {
                this.reply = reply;
                return this;
            }

            /**
             * SuggestionDisplay.
             */
            public Builder suggestionDisplay(String suggestionDisplay) {
                this.suggestionDisplay = suggestionDisplay;
                return this;
            }

            public ContentSuggestions build() {
                return new ContentSuggestions(this);
            } 

        } 

    }
    /**
     * 
     * {@link SendRcsMessageRequest} extends {@link TeaModel}
     *
     * <p>SendRcsMessageRequest</p>
     */
    public static class Content extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Media")
        private Media media;

        @com.aliyun.core.annotation.NameInMap("RichCard")
        private RichCard richCard;

        @com.aliyun.core.annotation.NameInMap("Suggestions")
        private java.util.List<ContentSuggestions> suggestions;

        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Content(Builder builder) {
            this.media = builder.media;
            this.richCard = builder.richCard;
            this.suggestions = builder.suggestions;
            this.text = builder.text;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Content create() {
            return builder().build();
        }

        /**
         * @return media
         */
        public Media getMedia() {
            return this.media;
        }

        /**
         * @return richCard
         */
        public RichCard getRichCard() {
            return this.richCard;
        }

        /**
         * @return suggestions
         */
        public java.util.List<ContentSuggestions> getSuggestions() {
            return this.suggestions;
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Media media; 
            private RichCard richCard; 
            private java.util.List<ContentSuggestions> suggestions; 
            private String text; 
            private String type; 

            private Builder() {
            } 

            private Builder(Content model) {
                this.media = model.media;
                this.richCard = model.richCard;
                this.suggestions = model.suggestions;
                this.text = model.text;
                this.type = model.type;
            } 

            /**
             * Media.
             */
            public Builder media(Media media) {
                this.media = media;
                return this;
            }

            /**
             * RichCard.
             */
            public Builder richCard(RichCard richCard) {
                this.richCard = richCard;
                return this;
            }

            /**
             * Suggestions.
             */
            public Builder suggestions(java.util.List<ContentSuggestions> suggestions) {
                this.suggestions = suggestions;
                return this;
            }

            /**
             * Text.
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * Type.
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Content build() {
                return new Content(this);
            } 

        } 

    }
}
