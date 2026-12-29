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
         * <p>The RCS agent ID used to send the message. Specify the platform agent ID under the current account. The ID must be exactly 20 Unicode code points in length and cannot consist entirely of whitespace characters. Do not specify the ID assigned by the supplier.</p>
         * 
         * <strong>example:</strong>
         * <p>RCSAGENT000000000001</p>
         */
        public Builder agentId(String agentId) {
            this.putQueryParameter("AgentId", agentId);
            this.agentId = agentId;
            return this;
        }

        /**
         * <p>The message content. You must specify the Type parameter and the corresponding content. If you use an SDK, pass the content object. If you construct an RPC request, serialize the content into a UTF-8 JSON string and encode it once according to the signature rules. The maximum size of the content after platform conversion is 250,000 bytes, which includes buttons, links, and escape characters, but excludes the media files themselves and the Extra parameter.</p>
         */
        public Builder content(Content content) {
            String contentShrink = shrink(content, "Content", "json");
            this.putQueryParameter("Content", contentShrink);
            this.content = content;
            return this;
        }

        /**
         * <p>The custom business string, such as an order ID or transaction ID, up to 256 Unicode code points. The downstream status receipt returns this value as-is in the root-level extra field. Do not use it to deduplicate send requests.</p>
         * 
         * <strong>example:</strong>
         * <p>APPT-001</p>
         */
        public Builder extra(String extra) {
            this.putQueryParameter("Extra", extra);
            this.extra = extra;
            return this;
        }

        /**
         * <p>The international mobile phone number of the recipient. Specify the country or region code and the mobile phone number. The number must contain 2 to 15 digits, cannot start with 0, and can be prefixed with a plus sign (+). Do not include spaces, hyphens, parentheses, or the 00 prefix. Mobile phone numbers in the Chinese mainland (+86) are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>+12025550123</p>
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
             * <p>The public HTTPS URL of the media file. This parameter is required. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>The public HTTPS URL of the thumbnail. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/media/appointment-thumb.jpg">https://example.com/media/appointment-thumb.jpg</a></p>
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
             * <p>The media file information. Provide the URL of the original file. You can also provide the URL of the thumbnail.</p>
             */
            public Builder contentInfo(ContentInfo contentInfo) {
                this.contentInfo = contentInfo;
                return this;
            }

            /**
             * <p>The media height applies only to media in cards. Omit this field when you send a standalone media message. Do not pass the card height example to this field.</p>
             * 
             * <strong>example:</strong>
             * <p>MEDIUM</p>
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
             * <p>The public HTTPS URL of the media file. This parameter is required. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>The public HTTPS URL of the thumbnail. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/media/appointment-thumb.jpg">https://example.com/media/appointment-thumb.jpg</a></p>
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
             * <p>The media file information. Provide the URL of the original file. You can also provide the URL of the thumbnail.</p>
             */
            public Builder contentInfo(MediaContentInfo contentInfo) {
                this.contentInfo = contentInfo;
                return this;
            }

            /**
             * <p>The height of the media in the card. This parameter is required when media is used. Valid values: SHORT, MEDIUM, and TALL. If CardWidth is set to SMALL, only SHORT and MEDIUM are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>MEDIUM</p>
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
             * <p>The supplementary description of the calendar event, such as notes for visiting the store. The description can contain up to 500 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Please arrive at the store 10 minutes in advance</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The end time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. The end time must be later than the start time.</p>
             * 
             * <strong>example:</strong>
             * <p>1796094000000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The start time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. Convert the time to a timestamp based on the time zone of the appointment location.</p>
             * 
             * <strong>example:</strong>
             * <p>1796090400000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The title of the calendar event, such as store appointment. This parameter is required when you create a calendar event. The title can contain up to 100 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Store appointment</p>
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
             * <p>The phone number used by the dial button. The number can contain only digits, plus signs (+), asterisks (*), and number signs (#). You can specify a short code supported by the service.</p>
             * 
             * <strong>example:</strong>
             * <p>+12025550124</p>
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
             * <p>The method used to open the link. BROWSER indicates that a browser is used. WEBVIEW indicates that an in-app web page is used. If you select WEBVIEW, you must also specify WebviewViewMode.</p>
             * 
             * <strong>example:</strong>
             * <p>WEBVIEW</p>
             */
            public Builder application(String application) {
                this.application = application;
                return this;
            }

            /**
             * <p>The description of the in-app web page. You can specify this parameter only when Application is set to WEBVIEW. The description can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Appointment details</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The HTTP or HTTPS URL that is opened after the user clicks the button. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * <p>The display mode of the in-app web page. This parameter is required when Application is set to WEBVIEW. Valid values: FULL (full screen), HALF (half screen), and TALL (tall screen). Omit this parameter if a browser is used.</p>
             * 
             * <strong>example:</strong>
             * <p>HALF</p>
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
             * <p>The latitude of the destination, in degrees. Valid values: -90 to 90. A positive value indicates north latitude, and a negative value indicates south latitude.</p>
             * 
             * <strong>example:</strong>
             * <p>1.2868</p>
             */
            public Builder latitude(Double latitude) {
                this.latitude = latitude;
                return this;
            }

            /**
             * <p>The longitude of the destination, in degrees. Valid values: -180 to 180. A positive value indicates east longitude, and a negative value indicates west longitude.</p>
             * 
             * <strong>example:</strong>
             * <p>103.8545</p>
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
             * <p>The name of the place displayed on the map marker, such as the store name. The label can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample store</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The latitude and longitude of the destination. Specify both Latitude and Longitude. If you use coordinates, omit the Query parameter.</p>
             */
            public Builder latLong(LatLong latLong) {
                this.latLong = latLong;
                return this;
            }

            /**
             * <p>The map search keyword, such as a place name or a detailed address. The keyword can contain up to 2,048 characters. This parameter and the LatLong parameter are mutually exclusive.</p>
             * 
             * <strong>example:</strong>
             * <p>Marina Bay, Singapore</p>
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
             * <p>Invites the user to create a calendar event. Specify the event title, start time, and end time. You can also add a description.</p>
             */
            public Builder createCalendarEventAction(CreateCalendarEventAction createCalendarEventAction) {
                this.createCalendarEventAction = createCalendarEventAction;
                return this;
            }

            /**
             * <p>Opens the dialer interface. If you select this action, specify the target number in the PhoneNumber parameter.</p>
             */
            public Builder dialAction(DialAction dialAction) {
                this.dialAction = dialAction;
                return this;
            }

            /**
             * <p>The fallback HTTPS URL that is opened when the terminal cannot perform the specified action. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
             */
            public Builder fallbackUrl(String fallbackUrl) {
                this.fallbackUrl = fallbackUrl;
                return this;
            }

            /**
             * <p>Opens the specified web page. Specify the Url parameter. You can use the Application parameter to specify how the URL is opened.</p>
             */
            public Builder openUrlAction(OpenUrlAction openUrlAction) {
                this.openUrlAction = openUrlAction;
                return this;
            }

            /**
             * <p>The business data returned when the user clicks the action button. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>dmlldw==</p>
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * <p>Invites the user to share the current location. If you select this action, pass an empty object {}. The user decides whether to share the location.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder shareLocationAction(java.util.Map<String, ?> shareLocationAction) {
                this.shareLocationAction = shareLocationAction;
                return this;
            }

            /**
             * <p>The text displayed on the action button, such as view appointment. This parameter is required when you set an action. The text can contain up to 25 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>View appointment</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * <p>Opens a map to view the specified location. Specify the latitude and longitude by using LatLong, or search for a place by using Query. You can specify only one of them.</p>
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
             * <p>The business data returned when the user selects the suggested reply. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Y29uZmlybQ==</p>
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * <p>The display text of the suggested reply, such as confirm store visit. This parameter is required when you set a suggested reply. The text can contain up to 25 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Confirm store visit</p>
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
             * <p>The action button. This parameter and the Reply parameter are mutually exclusive. Specify the Text and PostbackData parameters, and then select an action from opening a URL, dialing a number, viewing a location, sharing a location, or creating a calendar event.</p>
             */
            public Builder action(Action action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The suggested reply. This parameter and the Action parameter are mutually exclusive. Specify the Text parameter for the reply text that the user can select, and the PostbackData parameter used to identify the option.</p>
             */
            public Builder reply(Reply reply) {
                this.reply = reply;
                return this;
            }

            /**
             * <p>Persistent display applies only to message-level suggestions for text messages. For in-card suggestions, omit this field and do not pass PERSISTENT.</p>
             * 
             * <strong>example:</strong>
             * <p>PERSISTENT</p>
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
             * <p>The descriptive text of the card, such as appointment notes. Maximum of 2,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Please arrive at the store 10 minutes in advance</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The image or video displayed in the card. When using media, specify both ContentInfo and Height.</p>
             */
            public Builder media(CardContentsMedia media) {
                this.media = media;
                return this;
            }

            /**
             * <p>The list of suggestions for the current card. Each card supports up to 4 suggestions, which are counted separately from message-level suggestions. For each item, select a suggested reply or an action button.</p>
             */
            public Builder suggestions(java.util.List<Suggestions> suggestions) {
                this.suggestions = suggestions;
                return this;
            }

            /**
             * <p>The title of the card. Maximum of 200 characters. You must specify at least the title or media.</p>
             * 
             * <strong>example:</strong>
             * <p>Appointment reminder</p>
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
             * <p>The list of cards arranged in display order, containing 2 to 10 cards. Each card must include at least a title or media.</p>
             */
            public Builder cardContents(java.util.List<CardContents> cardContents) {
                this.cardContents = cardContents;
                return this;
            }

            /**
             * <p>The width of all cards in the carousel. A value of SMALL indicates narrow cards, and MEDIUM indicates medium-width cards. For narrow cards, the media height cannot be set to TALL.</p>
             * 
             * <strong>example:</strong>
             * <p>MEDIUM</p>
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
             * <p>The public HTTPS URL of the media file. This parameter is required. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/media/appointment.jpg">https://example.com/media/appointment.jpg</a></p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>The public HTTPS URL of the thumbnail. The URL can contain up to 2,048 characters. Omit the port or use port 443 to ensure that the file can be downloaded without logon. Do not include user credentials, control characters, or URL fragments.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/media/appointment-thumb.jpg">https://example.com/media/appointment-thumb.jpg</a></p>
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
             * <p>The media file information. Provide the URL of the original file. You can also provide the URL of the thumbnail.</p>
             */
            public Builder contentInfo(CardContentMediaContentInfo contentInfo) {
                this.contentInfo = contentInfo;
                return this;
            }

            /**
             * <p>The height of the media in the card. This parameter is required when media is used. Valid values: SHORT (short), MEDIUM (medium), and TALL (tall).</p>
             * 
             * <strong>example:</strong>
             * <p>MEDIUM</p>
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
             * <p>The supplementary description of the calendar event, such as notes for visiting the store. The description can contain up to 500 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Please arrive at the store 10 minutes in advance</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The end time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. The end time must be later than the start time.</p>
             * 
             * <strong>example:</strong>
             * <p>1796094000000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The start time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. Convert the time to a timestamp based on the time zone of the appointment location.</p>
             * 
             * <strong>example:</strong>
             * <p>1796090400000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The title of the calendar event, such as store appointment. This parameter is required when you create a calendar event. The title can contain up to 100 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Store appointment</p>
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
             * <p>The phone number used by the dial button. The number can contain only digits, plus signs (+), asterisks (*), and number signs (#). You can specify a short code supported by the service.</p>
             * 
             * <strong>example:</strong>
             * <p>+12025550124</p>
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
             * <p>The method used to open the link. BROWSER indicates that a browser is used. WEBVIEW indicates that an in-app web page is used. If you select WEBVIEW, you must also specify WebviewViewMode.</p>
             * 
             * <strong>example:</strong>
             * <p>WEBVIEW</p>
             */
            public Builder application(String application) {
                this.application = application;
                return this;
            }

            /**
             * <p>The description of the in-app web page. You can specify this parameter only when Application is set to WEBVIEW. The description can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Appointment details</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The HTTP or HTTPS URL that is opened after the user clicks the button. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * <p>The display mode of the in-app web page. This parameter is required when Application is set to WEBVIEW. Valid values: FULL (full screen), HALF (half screen), and TALL (tall screen). Omit this parameter if a browser is used.</p>
             * 
             * <strong>example:</strong>
             * <p>HALF</p>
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
             * <p>The latitude of the destination, in degrees. Valid values: -90 to 90. A positive value indicates north latitude, and a negative value indicates south latitude.</p>
             * 
             * <strong>example:</strong>
             * <p>1.2868</p>
             */
            public Builder latitude(Double latitude) {
                this.latitude = latitude;
                return this;
            }

            /**
             * <p>The longitude of the destination, in degrees. Valid values: -180 to 180. A positive value indicates east longitude, and a negative value indicates west longitude.</p>
             * 
             * <strong>example:</strong>
             * <p>103.8545</p>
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
             * <p>The name of the place displayed on the map marker, such as the store name. The label can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample store</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The latitude and longitude of the destination. Specify both Latitude and Longitude. If you use coordinates, omit the Query parameter.</p>
             */
            public Builder latLong(ViewLocationActionLatLong latLong) {
                this.latLong = latLong;
                return this;
            }

            /**
             * <p>The map search keyword, such as a place name or a detailed address. The keyword can contain up to 2,048 characters. This parameter and the LatLong parameter are mutually exclusive.</p>
             * 
             * <strong>example:</strong>
             * <p>Marina Bay, Singapore</p>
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
             * <p>Invites the user to create a calendar event. Specify the event title, start time, and end time. You can also add a description.</p>
             */
            public Builder createCalendarEventAction(ActionCreateCalendarEventAction createCalendarEventAction) {
                this.createCalendarEventAction = createCalendarEventAction;
                return this;
            }

            /**
             * <p>Opens the dialer interface. If you select this action, specify the target number in the PhoneNumber parameter.</p>
             */
            public Builder dialAction(ActionDialAction dialAction) {
                this.dialAction = dialAction;
                return this;
            }

            /**
             * <p>The fallback HTTPS URL that is opened when the terminal cannot perform the specified action. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
             */
            public Builder fallbackUrl(String fallbackUrl) {
                this.fallbackUrl = fallbackUrl;
                return this;
            }

            /**
             * <p>Opens the specified web page. Specify the Url parameter. You can use the Application parameter to specify how the URL is opened.</p>
             */
            public Builder openUrlAction(ActionOpenUrlAction openUrlAction) {
                this.openUrlAction = openUrlAction;
                return this;
            }

            /**
             * <p>The business data returned when the user clicks the action button. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>dmlldw==</p>
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * <p>Invites the user to share the current location. If you select this action, pass an empty object {}. The user decides whether to share the location.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder shareLocationAction(java.util.Map<String, ?> shareLocationAction) {
                this.shareLocationAction = shareLocationAction;
                return this;
            }

            /**
             * <p>The text displayed on the action button, such as view appointment. This parameter is required when you set an action. The text can contain up to 25 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>View appointment</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * <p>Opens a map to view the specified location. Specify the latitude and longitude by using LatLong, or search for a place by using Query. You can specify only one of them.</p>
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
             * <p>The business data returned when the user selects the suggested reply. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Y29uZmlybQ==</p>
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * <p>The display text of the suggested reply, such as confirm store visit. This parameter is required when you set a suggested reply. The text can contain up to 25 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Confirm store visit</p>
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
             * <p>The action button. This parameter and the Reply parameter are mutually exclusive. Specify the Text and PostbackData parameters, and then select an action from opening a URL, dialing a number, viewing a location, sharing a location, or creating a calendar event.</p>
             */
            public Builder action(SuggestionsAction action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The suggested reply. This parameter and the Action parameter are mutually exclusive. Specify the Text parameter for the reply text that the user can select, and the PostbackData parameter used to identify the option.</p>
             */
            public Builder reply(SuggestionsReply reply) {
                this.reply = reply;
                return this;
            }

            /**
             * <p>Persistent display applies only to message-level suggestions for text messages. For in-card suggestions, omit this field and do not pass PERSISTENT.</p>
             * 
             * <strong>example:</strong>
             * <p>PERSISTENT</p>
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
             * <p>The descriptive text of the card, such as appointment notes. Maximum of 2,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Please arrive at the store 10 minutes in advance</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The image or video displayed in the card. When using media, specify both ContentInfo and Height.</p>
             */
            public Builder media(CardContentMedia media) {
                this.media = media;
                return this;
            }

            /**
             * <p>The list of suggestions for the current card. Each card supports up to 4 suggestions, which are counted separately from message-level suggestions. For each item, select a suggested reply or an action button.</p>
             */
            public Builder suggestions(java.util.List<CardContentSuggestions> suggestions) {
                this.suggestions = suggestions;
                return this;
            }

            /**
             * <p>The title of the card. Maximum of 200 characters. You must specify at least the title or media.</p>
             * 
             * <strong>example:</strong>
             * <p>Appointment reminder</p>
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
             * <p>The content of the standalone card. You must provide at least a title or media. You can also add a description and in-card suggestions.</p>
             */
            public Builder cardContent(CardContent cardContent) {
                this.cardContent = cardContent;
                return this;
            }

            /**
             * <p>The layout of the standalone card. HORIZONTAL indicates a horizontal layout. You must specify ThumbnailImageAlignment, and the card cannot contain only media. VERTICAL indicates a vertical layout. Omit ThumbnailImageAlignment.</p>
             * 
             * <strong>example:</strong>
             * <p>HORIZONTAL</p>
             */
            public Builder cardOrientation(String cardOrientation) {
                this.cardOrientation = cardOrientation;
                return this;
            }

            /**
             * <p>The thumbnail alignment for horizontal cards. LEFT indicates left-aligned, and RIGHT indicates right-aligned. This parameter is required only when CardOrientation is set to HORIZONTAL. Omit this parameter for vertical layouts.</p>
             * 
             * <strong>example:</strong>
             * <p>LEFT</p>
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
             * <p>The carousel card. When sending a carousel message, specify the card width in CardWidth and the list of cards in CardContents.</p>
             */
            public Builder carouselCard(CarouselCard carouselCard) {
                this.carouselCard = carouselCard;
                return this;
            }

            /**
             * <p>The standalone card. When sending a standalone card, specify the card orientation in CardOrientation and the card content in CardContent.</p>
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
             * <p>The supplementary description of the calendar event, such as notes for visiting the store. The description can contain up to 500 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Please arrive at the store 10 minutes in advance</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The end time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. The end time must be later than the start time.</p>
             * 
             * <strong>example:</strong>
             * <p>1796094000000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The start time of the event. Specify the number of milliseconds that have elapsed since 00:00:00 UTC on January 1, 1970. Convert the time to a timestamp based on the time zone of the appointment location.</p>
             * 
             * <strong>example:</strong>
             * <p>1796090400000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The title of the calendar event, such as store appointment. This parameter is required when you create a calendar event. The title can contain up to 100 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Store appointment</p>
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
             * <p>The phone number used by the dial button. The number can contain only digits, plus signs (+), asterisks (*), and number signs (#). You can specify a short code supported by the service.</p>
             * 
             * <strong>example:</strong>
             * <p>+12025550124</p>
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
             * <p>The method used to open the link. BROWSER indicates that a browser is used. WEBVIEW indicates that an in-app web page is used. If you select WEBVIEW, you must also specify WebviewViewMode.</p>
             * 
             * <strong>example:</strong>
             * <p>WEBVIEW</p>
             */
            public Builder application(String application) {
                this.application = application;
                return this;
            }

            /**
             * <p>The description of the in-app web page. You can specify this parameter only when Application is set to WEBVIEW. The description can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Appointment details</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The HTTP or HTTPS URL that is opened after the user clicks the button. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            /**
             * <p>The display mode of the in-app web page. This parameter is required when Application is set to WEBVIEW. Valid values: FULL (full screen), HALF (half screen), and TALL (tall screen). Omit this parameter if a browser is used.</p>
             * 
             * <strong>example:</strong>
             * <p>HALF</p>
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
             * <p>The latitude of the destination, in degrees. Valid values: -90 to 90. A positive value indicates north latitude, and a negative value indicates south latitude.</p>
             * 
             * <strong>example:</strong>
             * <p>1.2868</p>
             */
            public Builder latitude(Double latitude) {
                this.latitude = latitude;
                return this;
            }

            /**
             * <p>The longitude of the destination, in degrees. Valid values: -180 to 180. A positive value indicates east longitude, and a negative value indicates west longitude.</p>
             * 
             * <strong>example:</strong>
             * <p>103.8545</p>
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
             * <p>The name of the place displayed on the map marker, such as the store name. The label can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample store</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The latitude and longitude of the destination. Specify both Latitude and Longitude. If you use coordinates, omit the Query parameter.</p>
             */
            public Builder latLong(ActionViewLocationActionLatLong latLong) {
                this.latLong = latLong;
                return this;
            }

            /**
             * <p>The map search keyword, such as a place name or a detailed address. The keyword can contain up to 2,048 characters. This parameter and the LatLong parameter are mutually exclusive.</p>
             * 
             * <strong>example:</strong>
             * <p>Marina Bay, Singapore</p>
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
             * <p>Invites the user to create a calendar event. Specify the event title, start time, and end time. You can also add a description.</p>
             */
            public Builder createCalendarEventAction(SuggestionsActionCreateCalendarEventAction createCalendarEventAction) {
                this.createCalendarEventAction = createCalendarEventAction;
                return this;
            }

            /**
             * <p>Opens the dialer interface. If you select this action, specify the target number in the PhoneNumber parameter.</p>
             */
            public Builder dialAction(SuggestionsActionDialAction dialAction) {
                this.dialAction = dialAction;
                return this;
            }

            /**
             * <p>The fallback HTTPS URL that is opened when the terminal cannot perform the specified action. The URL can contain up to 2,048 characters. Do not include user credentials or control characters.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/appointments/APPT-001">https://example.com/appointments/APPT-001</a></p>
             */
            public Builder fallbackUrl(String fallbackUrl) {
                this.fallbackUrl = fallbackUrl;
                return this;
            }

            /**
             * <p>Opens the specified web page. Specify the Url parameter. You can use the Application parameter to specify how the URL is opened.</p>
             */
            public Builder openUrlAction(SuggestionsActionOpenUrlAction openUrlAction) {
                this.openUrlAction = openUrlAction;
                return this;
            }

            /**
             * <p>The business data returned when the user clicks the action button. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>dmlldw==</p>
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * <p>Invites the user to share the current location. If you select this action, pass an empty object {}. The user decides whether to share the location.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder shareLocationAction(java.util.Map<String, ?> shareLocationAction) {
                this.shareLocationAction = shareLocationAction;
                return this;
            }

            /**
             * <p>The text displayed on the action button, such as view appointment. This parameter is required when you set an action. The text can contain up to 25 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>View appointment</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * <p>Opens a map to view the specified location. Specify the latitude and longitude by using LatLong, or search for a place by using Query. You can specify only one of them.</p>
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
             * <p>The business data returned when the user selects the suggested reply. Encode 1 to 1,536 bytes of data into a standard Base64 string. Retain the required equal signs at the end. The encoded string can contain up to 2,048 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Y29uZmlybQ==</p>
             */
            public Builder postbackData(String postbackData) {
                this.postbackData = postbackData;
                return this;
            }

            /**
             * <p>The display text of the suggested reply, such as confirm store visit. This parameter is required when you set a suggested reply. The text can contain up to 25 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Confirm store visit</p>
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
             * <p>The action button. This parameter and the Reply parameter are mutually exclusive. Specify the Text and PostbackData parameters, and then select an action from opening a URL, dialing a number, viewing a location, sharing a location, or creating a calendar event.</p>
             */
            public Builder action(ContentSuggestionsAction action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The suggested reply. This parameter and the Action parameter are mutually exclusive. Specify the Text parameter for the reply text that the user can select, and the PostbackData parameter used to identify the option.</p>
             */
            public Builder reply(ContentSuggestionsReply reply) {
                this.reply = reply;
                return this;
            }

            /**
             * <p>The display mode of the suggestion. You can set this parameter to PERSISTENT only for message-level suggestions of TEXT messages, which indicates that the suggestions are persistently displayed. A maximum of four persistent suggestions can be set. Omit this parameter in other cases.</p>
             * 
             * <strong>example:</strong>
             * <p>PERSISTENT</p>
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
             * <p>The image or video of the standalone media message. This parameter is required when Type is set to MEDIA. Specify the ContentInfo parameter and omit the Height parameter.</p>
             */
            public Builder media(Media media) {
                this.media = media;
                return this;
            }

            /**
             * <p>The rich media card. If Type is CARD, specify only StandaloneCard. If Type is CAROUSEL, specify only CarouselCard.</p>
             */
            public Builder richCard(RichCard richCard) {
                this.richCard = richCard;
                return this;
            }

            /**
             * <p>The list of message-level suggestions. A maximum of 11 suggestions are supported and displayed in the array order. For each item, select either a suggested reply or an action button.</p>
             */
            public Builder suggestions(java.util.List<ContentSuggestions> suggestions) {
                this.suggestions = suggestions;
                return this;
            }

            /**
             * <p>The body of the text message. This parameter is required when Type is set to TEXT. The body can contain up to 3,072 characters and cannot consist entirely of whitespace characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Your appointment is scheduled for 10:00 AM tomorrow. Please confirm whether you will visit the store</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * <p>The message type. This parameter is required and case-sensitive. TEXT indicates a text message. Specify the Text parameter. MEDIA indicates a standalone media message. Specify the Media parameter. CARD indicates a standalone card. Specify the RichCard.StandaloneCard parameter. CAROUSEL indicates a carousel card. Specify the RichCard.CarouselCard parameter. Specify only the content that corresponds to the message type.</p>
             * 
             * <strong>example:</strong>
             * <p>TEXT</p>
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
