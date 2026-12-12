package tw.nekomimi.nekogram.helpers;

import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

import tw.nekomimi.nekogram.NekoConfig;

public class MessageFilterHelper {

    public static ArrayList<TLRPC.MessageEntity> checkBlockedEntities(MessageObject messageObject, ArrayList<TLRPC.MessageEntity> original) {
        if (messageObject.shouldBlockMessage() && messageObject.messageOwner.message != null) {
            ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>(original);
            var spoiler = new TLRPC.TL_messageEntitySpoiler();
            spoiler.offset = 0;
            spoiler.length = messageObject.messageOwner.message.length();
            entities.add(spoiler);
            var quote = new TLRPC.TL_messageEntityBlockquote();
            quote.offset = 0;
            quote.length = messageObject.messageOwner.message.length();
            quote.collapsed = true;
            entities.add(quote);
            return entities;
        } else {
            return original;
        }
    }

    public static ArrayList<TLRPC.MessageEntity> checkBlockedEntities(MessageObject messageObject) {
        return checkBlockedEntities(messageObject, messageObject.messageOwner.entities);
    }

    public static boolean shouldBlockMessage(MessageObject message) {
        if (message.messageOwner == null || message.storyItem != null) {
            return false;
        }
        if (NekoConfig.absoluteBlock && shouldAbsolutelyBlockMessage(message)) {
            return true;
        }
        if (!NekoConfig.ignoreBlocked) {
            return false;
        }
        if (isUserBlocked(message.currentAccount, message.getFromChatId())) {
            return true;
        }
        if (message.messageOwner.fwd_from == null || message.messageOwner.fwd_from.from_id == null) {
            return false;
        }
        return isUserBlocked(message.currentAccount, MessageObject.getPeerId(message.messageOwner.fwd_from.from_id));
    }

    public static boolean isUserBlocked(int currentAccount, long id) {
        if (id == 0 || id == UserConfig.getInstance(currentAccount).getClientUserId()) {
            return false;
        }
        var messagesController = MessagesController.getInstance(currentAccount);
        var userFull = messagesController.getUserFull(id);
        return (userFull != null && userFull.blocked) || messagesController.blockePeers.indexOfKey(id) >= 0;
    }

    public static boolean isAbsolutelyBlockedUser(int currentAccount, long id) {
        return NekoConfig.absoluteBlock && isUserBlocked(currentAccount, id);
    }

    public static boolean shouldAbsolutelyBlockMessage(int currentAccount, TLRPC.Message message) {
        if (!NekoConfig.absoluteBlock || message == null) {
            return false;
        }
        if (message.from_id != null && isUserBlocked(currentAccount, MessageObject.getPeerId(message.from_id))) {
            return true;
        }
        if (message.fwd_from != null) {
            if (message.fwd_from.from_id != null && isUserBlocked(currentAccount, MessageObject.getPeerId(message.fwd_from.from_id))) {
                return true;
            }
            if (message.fwd_from.saved_from_peer != null && isUserBlocked(currentAccount, MessageObject.getPeerId(message.fwd_from.saved_from_peer))) {
                return true;
            }
            if (message.fwd_from.saved_from_id != null && isUserBlocked(currentAccount, MessageObject.getPeerId(message.fwd_from.saved_from_id))) {
                return true;
            }
        }
        long dialogId = MessageObject.getDialogId(message);
        return dialogId > 0 && isUserBlocked(currentAccount, dialogId);
    }

    public static boolean shouldAbsolutelyBlockMessage(MessageObject message) {
        if (!NekoConfig.absoluteBlock || message == null || message.messageOwner == null) {
            return false;
        }
        if (isUserBlocked(message.currentAccount, message.getFromChatId()) || isUserBlocked(message.currentAccount, message.getSenderId())) {
            return true;
        }
        return shouldAbsolutelyBlockMessage(message.currentAccount, message.messageOwner);
    }

    public static boolean shouldHideReplyPreview(MessageObject message) {
        if (!NekoConfig.absoluteBlock || message == null) {
            return false;
        }
        if (message.replyMessageObject != null && shouldAbsolutelyBlockMessage(message.replyMessageObject)) {
            return true;
        }
        if (message.messageOwner != null && message.messageOwner.reply_to != null) {
            var replyTo = message.messageOwner.reply_to;
            if (replyTo.peer != null && isUserBlocked(message.currentAccount, MessageObject.getPeerId(replyTo.peer))) {
                return true;
            }
            if (replyTo.reply_from != null) {
                if (replyTo.reply_from.from_id != null && isUserBlocked(message.currentAccount, MessageObject.getPeerId(replyTo.reply_from.from_id))) {
                    return true;
                }
                if (replyTo.reply_from.saved_from_peer != null && isUserBlocked(message.currentAccount, MessageObject.getPeerId(replyTo.reply_from.saved_from_peer))) {
                    return true;
                }
                if (replyTo.reply_from.saved_from_id != null && isUserBlocked(message.currentAccount, MessageObject.getPeerId(replyTo.reply_from.saved_from_id))) {
                    return true;
                }
            }
        }
        return false;
    }

}
